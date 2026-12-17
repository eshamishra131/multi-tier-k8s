# API source goes here (Java / Spring Boot or plain servlet).

## Minimum viable endpoints
- `GET /healthz`   -> 200 (used by k8s liveness probe)
- `GET /readyz`    -> 200 when DB reachable (used by readiness probe)
- `GET /api/teams` -> reads from MySQL (proves the 3-tier chain)

The two health endpoints matter: they are what `k8s/20-api-deployment.yaml`
wires into the probes.