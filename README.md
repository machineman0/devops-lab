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

## Week 2 – Docker

### What I learned
- **Images vs containers:** An image is a read-only template made of layers. A container is a running instance with its own thin writable layer, which is deleted together with the container.
- **Layer caching:** Every `RUN`, `COPY` and `ADD` creates a layer. When a layer changes, every layer after it is rebuilt. Dependency files (`pom.xml`, `package.json`) are copied before the source code, so a code change rebuilds in seconds instead of minutes.
- **Multi-stage builds:** The build stage (Maven + JDK, Node) produces the artifact. The runtime stage (JRE, Nginx) only receives that artifact via `COPY --from=build`, so build tools never reach production.
- **Build context and `.dockerignore`:** Everything in the build context is sent to the builder. `.dockerignore` keeps `target/`, `node_modules/`, `.git` and `.env` out.
- **Networking:** On a user-defined bridge network, containers find each other by name (`backend:8080`). Containers talk to each other on the container port. `-p host:container` only opens a door from the host, so only the entry point needs a published port.
- **Volumes:** Named volumes keep data (e.g. PostgreSQL) independent of the container lifecycle. Bind mounts map a host folder into a container: useful in development, not for production code.
- **Hardening:** Following least privilege, both images run as non-root users (`app`, `nginx`). The jar is owned by root and read-only for the app user. Switching to an Alpine base reduced the backend image from 521 MB to 340 MB. Ports below 1024 require root, so the unprivileged Nginx listens on 8080.

### Images
| Image | Runtime base | User | Port |
| --- | --- | --- | --- |
| `devops-lab/backend:0.2` | `eclipse-temurin:21-jre-alpine` | `app` | 8080 |
| `devops-lab/frontend:0.2` | `nginxinc/nginx-unprivileged:alpine` | `nginx` | 8080 |

```bash
docker build -t devops-lab/backend:0.2 ./backend
docker build -t devops-lab/frontend:0.2 ./frontend
docker run -d -p 8080:8080 --name backend devops-lab/backend:0.2
docker run -d -p 3000:8080 --name frontend devops-lab/frontend:0.2
```

Known gap: `/api` calls from the frontend return 404 until the Nginx reverse proxy is added in week 3.
