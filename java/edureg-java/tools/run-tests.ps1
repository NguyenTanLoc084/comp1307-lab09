param(
  [switch]$Jacoco,
  [Parameter(ValueFromRemainingArguments=$true)]
  [string[]]$Classes
)
$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
$m2 = "$env:USERPROFILE\.m2\repository"
$jars = @(
  "$m2\org\junit\jupiter\junit-jupiter-api\5.11.4\junit-jupiter-api-5.11.4.jar",
  "$m2\org\junit\jupiter\junit-jupiter-engine\5.11.4\junit-jupiter-engine-5.11.4.jar",
  "$m2\org\junit\jupiter\junit-jupiter-params\5.11.4\junit-jupiter-params-5.11.4.jar",
  "$m2\org\junit\platform\junit-platform-commons\1.11.4\junit-platform-commons-1.11.4.jar",
  "$m2\org\junit\platform\junit-platform-engine\1.11.4\junit-platform-engine-1.11.4.jar",
  "$m2\org\junit\platform\junit-platform-launcher\1.11.4\junit-platform-launcher-1.11.4.jar",
  "$m2\org\opentest4j\opentest4j\1.3.0\opentest4j-1.3.0.jar",
  "$m2\org\apiguardian\apiguardian-api\1.1.2\apiguardian-api-1.1.2.jar",
  "$m2\org\mockito\mockito-core\5.14.2\mockito-core-5.14.2.jar",
  "$m2\org\mockito\mockito-junit-jupiter\5.14.2\mockito-junit-jupiter-5.14.2.jar",
  "$m2\net\bytebuddy\byte-buddy\1.15.4\byte-buddy-1.15.4.jar",
  "$m2\net\bytebuddy\byte-buddy-agent\1.15.4\byte-buddy-agent-1.15.4.jar",
  "$m2\org\objenesis\objenesis\3.3\objenesis-3.3.jar",
  "$m2\org\jacoco\org.jacoco.core\0.8.12\org.jacoco.core-0.8.12.jar",
  "$m2\org\ow2\asm\asm\9.7.1\asm-9.7.1.jar",
  "$m2\org\ow2\asm\asm-commons\9.7.1\asm-commons-9.7.1.jar",
  "$m2\org\ow2\asm\asm-tree\9.7.1\asm-tree-9.7.1.jar"
)
$cp = ($jars -join ';')
$outMain = "$root\target\classes"
$outTest = "$root\target\test-classes"
foreach ($d in @($outMain, $outTest)) {
  if (Test-Path $d) { Remove-Item $d -Recurse -Force }
  New-Item -ItemType Directory $d | Out-Null
}
$javac = 'D:\JAVA\bin\javac.exe'
$java  = 'D:\JAVA\bin\java.exe'

$mainSrc = @(Get-ChildItem "$root\src\main\java" -Recurse -Filter *.java | % FullName)
& $javac --release 17 -g -encoding UTF-8 -d $outMain $mainSrc
if ($LASTEXITCODE -ne 0) { exit 1 }

$testSrc = @(Get-ChildItem "$root\src\test\java" -Recurse -Filter *.java | % FullName) +
           "$root\tools\RunTests.java" + "$root\tools\JacocoSummary.java"
& $javac --release 17 -g -encoding UTF-8 -cp "$outMain;$cp" -d $outTest $testSrc
if ($LASTEXITCODE -ne 0) { exit 1 }

if (Test-Path "$root\src\test\resources") {
  Copy-Item "$root\src\test\resources\*" $outTest -Recurse -Force
}

$javaArgs = @('-Dfile.encoding=UTF-8', '-Dnet.bytebuddy.experimental=true', "-javaagent:$m2\net\bytebuddy\byte-buddy-agent\1.15.4\byte-buddy-agent-1.15.4.jar")
$execFile = "$root\target\jacoco.exec"
if (Test-Path $execFile) { Remove-Item $execFile -Force }
if ($Jacoco) {
  $javaArgs += "-javaagent:$m2\org\jacoco\org.jacoco.agent\0.8.12\org.jacoco.agent-0.8.12-runtime.jar=destfile=$execFile,includes=edu.edureg.*"
}
$javaArgs += @('-cp', "$outTest;$outMain;$cp", 'RunTests') + $Classes
& $java @javaArgs
$exitCode = $LASTEXITCODE

if ($Jacoco -and (Test-Path $execFile)) {
  Write-Host "`n--- JACOCO COVERAGE ---"
  & $java '-Dfile.encoding=UTF-8' -cp "$outTest;$cp" JacocoSummary $execFile $outMain
}
exit $exitCode
