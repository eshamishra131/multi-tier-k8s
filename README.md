# Project:- Multi-Tier Microservices on Kubernetes

**Goal:** run a 3-tier app (Nginx frontend -> Java API -> MySQL) on Kubernetes the way a production team would: TLS ingress, probes, autoscaling, least-privilege access.

## Architecture
```
browser -> Ingress (TLS) -> frontend Service (Nginx)
                         -> api Service (Java) -> mysql Service (Statefulset + PVC)
```
- HPA scales the API tier on CPU
- NetworkPolicy: MySQL only accepts traffic from API pods
- One ServiceAccount per tier (least privilege)

## Layout
- `app/` - Docker builds (frontend Nginx, API, MySQL init script)
- `docker-compose.yaml` - local dev equivalent of the k8s setup
- `k8s/` - all manifests, numbered in apply order

## Steps
1. `docker compose up` - verify the app works locally
2. `kind create cluster` (or minikube)
3. `kubectl apply -f k8s/` in order
4. Test: rolling update (`kubectl set image`), rollback (`kubectl rollout undo`), node drain, HPA scale-out under load (`kubectl run` a loadgen)