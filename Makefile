clean:
	mvn clean

build: clean
	mvn install

dockerize: clean build
	mvn jib:build

run:
	mvn spring-boot:run