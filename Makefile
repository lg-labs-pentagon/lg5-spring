
jvm-test-build:
	./gradlew :lg5-jvm-test:build
jvm-test-test:
	./gradlew :lg5-jvm-test:test
jvm-test-publish:
	./gradlew :lg5-jvm-test:publishToMavenLocal

spring-parent-build:
	./gradlew :lg5-spring-parent:build
spring-parent-publish:
	./gradlew :lg5-spring-parent:publishToMavenLocal --warning-mode all

jvm-publish:
	jvm-test-publish

all-build:
	./gradlew build --warning-mode all

publish-local:
	@test -n "$(VERSION)" || (echo "VERSION is required, for example: make publish-local VERSION=1.0.0-alpha.lg93.1" && exit 1)
	@test ! -e "$(HOME)/.m2/repository/com/lg5/spring/lg5-spring-parent/$(VERSION)" || (echo "Version $(VERSION) already exists in Maven local; choose a new version" && exit 1)
	./gradlew publishToMavenLocal -Pversion=$(VERSION) --warning-mode all


gradle-update:
	./gradlew wrapper --gradle-version=9.5.1
