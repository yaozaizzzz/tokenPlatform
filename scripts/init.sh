#!/usr/bin/env sh
set -eu
[ -f .env ] || cp .env.example .env
echo "Created .env; replace all change_me secrets before production."

