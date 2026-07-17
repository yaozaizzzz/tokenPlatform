FROM ghcr.io/berriai/litellm:main-v1.77.7-stable
COPY config.yaml /app/config.yaml
RUN test -s /app/config.yaml
CMD ["--config","/app/config.yaml","--port","4000"]

