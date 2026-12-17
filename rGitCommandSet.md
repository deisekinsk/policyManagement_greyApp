# Git Commands Used in This Setup

### Check Branches

```bash
git branch                      # Show local branches
git branch -r                   # Show remote branches
git branch -a                   # Show all branches
```

### Rename Branch

```bash
git branch -M main              # Rename current branch to main
```

### Check Repository Status

```bash
git status                      # Show working tree status
```

### View Commit History

```bash
git log --oneline --graph --decorate -5    # Show recent commits
git log origin/main --oneline -5           # Show remote commit history
```

### Remote Repository

```bash
git remote -v                   # Show remote URLs
```

### Pull Changes

```bash
git pull origin main                                # Pull from remote main
git pull origin main --allow-unrelated-histories    # Merge unrelated histories
```

### Push Changes

```bash
git push -u origin main         # First push and set upstream
git push origin main --force    # Force push local history
```

### Delete Branches

```bash
git branch -d master            # Delete local branch
git branch -D master            # Force delete local branch
git push origin --delete master # Delete remote branch
```

### Clean Up

```bash
git fetch --prune               # Remove stale remote references
```

### List all class

```powershell
Get-ChildItem .\src\main\java -Recurse -Filter *.java |
Select-Object FullName          # Remove stale remote references
```

### Show the content of a class

```powershell
Get-Content .\src\main\java\com\policyManagement\greyApp\service\PolicyService.java
```

### Show the content of a class

```powershell
$files = @(
    "CustomerRequestDTO.java",
    "CustomerResponseDTO.java",
    "PhysicalAddressDTO.java"
)

foreach ($file in $files) {
    Write-Host "`n========== $file ==========" -ForegroundColor Cyan
    Get-Content ".\src\main\java\com\policyManagement\greyApp\dto\$file"
}
```

### Create class files in package

```powershell
$path = ".\src\main\java\com\policyManagement\greyApp\mapper"

New-Item -ItemType Directory -Force -Path $path

@"
package com.policyManagement.greyApp.mapper;

public class PhysicalAddressMapper {

}
"@ | Set-Content "$path\PhysicalAddressMapper.java"

@"
package com.policyManagement.greyApp.mapper;

public class CustomerMapper {

}
"@ | Set-Content "$path\CustomerMapper.java"

@"
package com.policyManagement.greyApp.mapper;

public class PolicyMapper {

}
"@ | Set-Content "$path\PolicyMapper.java"
```


ps.: include aula class to investigation the code by powershell; arquitetural flow; and miss class and dependencies