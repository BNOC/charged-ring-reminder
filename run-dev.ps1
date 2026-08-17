# Launches RuneLite with developer mode ENABLED so sideloaded plugins actually load.
#
# Why this exists: the official launcher sets -Drunelite.launcher.version=<x>, and
# RuneLite computes
#     developerMode = options.has("developer-mode") && getLauncherVersion() == null
# so --developer-mode is SILENTLY IGNORED under the launcher, and
# PluginManager.loadSideLoadPlugins() returns immediately. Starting the client
# directly, without that property, is the only way to get sideloading.
#
# Close the normal RuneLite first, then run:  .\run-dev.ps1

$jre  = "$env:LOCALAPPDATA\RuneLite\jre\bin\java.exe"
$repo = "$env:USERPROFILE\.runelite\repository2"

if (-not (Test-Path $jre))  { throw "Bundled JRE not found at $jre" }
if (-not (Test-Path $repo)) { throw "RuneLite repository not found at $repo" }

# repository2 keeps OLD client versions too; putting them all on the classpath
# lets an outdated client win. Pin to the version injected-client is built for.
$injected = Get-ChildItem "$repo\injected-client-*.jar" |
            Sort-Object LastWriteTime -Descending | Select-Object -First 1
if (-not $injected) { throw "No injected-client jar found in $repo" }
$ver = $injected.BaseName -replace '^injected-client-', ''
Write-Host "Using RuneLite $ver"

$jars = Get-ChildItem "$repo\*.jar" | Where-Object {
    # keep everything except stale copies of the versioned client/api jars
    -not ($_.Name -match '^(client|runelite-api|injected-client)-' -and $_.Name -notmatch [regex]::Escape($ver))
}
$cp = ($jars | ForEach-Object { $_.FullName }) -join ';'

& $jre -ea -Xmx768m -Xss2m -cp $cp net.runelite.client.RuneLite --developer-mode @args
