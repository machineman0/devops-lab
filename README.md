# devops-lab

## Week 1 – Linux, Bash, Networking, Git

### What I learned
- **File permissions:** `rwx` = 4/2/1 per user/group/other. `755` for scripts, `644` for regular files. `chmod +x` makes a file executable.
- **Processes:** `ps aux | grep`, `kill` sends SIGTERM (graceful), `kill -9` sends SIGKILL. `docker stop` uses the same SIGTERM → SIGKILL flow.
- **Networking:** DNS resolves names to IPs (`dig`), ports identify services (22 SSH, 443 HTTPS, 5432 PostgreSQL). `curl -I` shows HTTP status codes (2xx ok, 4xx client error, 5xx server error).
- **Bash:** variables, `if [ ]`, `for` loops, pipes, heredoc, `$(...)` command substitution.
- **Exit codes:** `0` = success, non-zero = failure. CI pipelines rely on this to stop a broken build.
- **Git:** conventional commits, `--amend`, branch + pull request workflow, SSH auth with GitHub.

### Scripts
| Script | Purpose |
| --- | --- |
| `scripts/healthcheck.sh <url>` | Checks if a URL returns HTTP 200, exits 1 otherwise |
| `scripts/check-all.sh` | Runs the healthcheck for every URL in `scripts/urls.txt` |
Run: ./scripts/check-all.sh
