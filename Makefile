.PHONY: up down clean test health smoke
up:
	docker compose up -d --build
down:
	docker compose down
clean:
	docker compose down -v
test:
	cd backend && mvn test
	cd frontend && npm install && npm run type-check && npm run build
health:
	bash scripts/health-check.sh
smoke:
	bash scripts/smoke-test.sh

