# cicd-demo

Maven-Projekt mit GitHub-Actions-Pipeline (`.github/workflows/ci.yml`).

    build -> test + lint (parallel) -> report -> deploy (GitHub Pages)

| GitLab               | GitHub Actions                     |
|----------------------|------------------------------------|
| `.gitlab-ci.yml`     | `.github/workflows/ci.yml`         |
| `stages`             | `needs`                            |
| `script`             | `run`                              |
| `image`              | `runs-on` und `actions/setup-java` |
| `variables`          | `env`                              |
| `artifacts`          | `actions/upload-artifact`          |
| `pages`-Job          | `report` und `deploy`              |

"Deploy" heisst hier: Die Test- und Coverage-Reports werden auf GitHub Pages
veröffentlicht. Das JAR liegt als Artefakt beim Pipeline-Lauf.

Lokal ausführen: `mvn verify checkstyle:check site`
