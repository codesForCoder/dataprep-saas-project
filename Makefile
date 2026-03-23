start-fresh:
	rm -rf ./treafik-server/data/certs/cloudflare-acme.json
	docker compose -f treafik-server/docker-compose.yaml up -d
	docker compose -f treafik-server/monitoring/docker-compose.yaml up -d
	docker compose -f keykloak-server/docker-compose.yaml up -d
	docker compose -f docker-compose.yaml up -d --build gateway --build backend

start-quick:
	docker compose -f treafik-server/docker-compose.yaml up -d
	docker compose -f treafik-server/monitoring/docker-compose.yaml up -d
	docker compose -f keykloak-server/docker-compose.yaml up -d
	docker compose -f docker-compose.yaml up -d

start-build:
	docker compose -f treafik-server/docker-compose.yaml up -d
	docker compose -f treafik-server/monitoring/docker-compose.yaml up -d
	docker compose -f keykloak-server/docker-compose.yaml up -d
	docker compose -f docker-compose.yaml up -d --build gateway --build backend

stop:
	docker compose -f treafik-server/monitoring/docker-compose.yaml down
	docker compose -f keykloak-server/docker-compose.yaml down
	docker compose -f docker-compose.yaml down
	docker compose -f treafik-server/docker-compose.yaml down

logs-tail:
	docker compose -f treafik-server/docker-compose.yaml logs -f

logs-tail-monitoring:
	docker compose -f treafik-server/monitoring/docker-compose.yaml logs -f

logs-tail-keykloak:
	docker compose -f keykloak-server/docker-compose.yaml logs -f

logs-tail-gateway-backend:
	docker compose -f docker-compose.yaml logs -f

#https://tenant1.dataprep1.inditech.art/auth/login

