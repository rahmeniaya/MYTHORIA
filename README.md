# Mythoria – Config Server
**This branch contains the Spring Cloud Config Server and the centralized configuration files for all Mythoria microservices.**

The Config Server runs on port 8888 and retrieves YAML files from this branch.

##  Connect your microservice to Config Server

In your microservice's ***src/main/resources/application.properties***, add:

```spring.application.name=YOUR-SERVICE-NAME```
```spring.config.import=configserver:http://localhost:8888```

Replace YOUR-SERVICE-NAME with your actual service name.

For example, if your service name is player-service:

```spring.application.name=player-service```
```spring.config.import=configserver:http://localhost:8888```

**Important: The application name must match the YAML filename.**
