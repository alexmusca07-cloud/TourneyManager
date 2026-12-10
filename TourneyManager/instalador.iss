[Setup]
AppName=TourneyManager
AppVersion=1.0.0
AppPublisher=Aragon eSports Club
DefaultDirName={autopf}\TourneyManager
DefaultGroupName=TourneyManager
SetupIconFile=recursos\icono.ico
UninstallDisplayIcon={app}\TourneyManager.exe
OutputDir=build\installer
OutputBaseFilename=TourneyManager-1.0.0-setup
Compression=lzma2
SolidCompression=yes
ArchitecturesInstallIn64BitMode=x64compatible

[Languages]
Name: "spanish"; MessagesFile: "compiler:Languages\Spanish.isl"

[Tasks]
Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"

[Files]
Source: "build\jpackage\TourneyManager\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\TourneyManager"; Filename: "{app}\TourneyManager.exe"
Name: "{autodesktop}\TourneyManager"; Filename: "{app}\TourneyManager.exe"; Tasks: desktopicon

[Run]
Filename: "{app}\TourneyManager.exe"; Description: "{cm:LaunchProgram,TourneyManager}"; Flags: nowait postinstall skipifsilent