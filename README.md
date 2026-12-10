# Spring Boot Jasypt Encrypt Demo

[![Java CI with Maven](https://github.com/hendisantika/springboot-jasypt-encrypt-demo/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/springboot-jasypt-encrypt-demo/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?logo=springboot)
![Jasypt](https://img.shields.io/badge/jasypt--spring--boot-5.0.0-blue)

This is a Spring Boot application which shows how to encrypt property values (e.g. passwords, secrets) using
[Jasypt](http://www.jasypt.org/) via [jasypt-spring-boot](https://github.com/ulisesbocchio/jasypt-spring-boot).

## Tech Stack

| Component            | Version |
|----------------------|---------|
| Java (JDK)           | 25      |
| Spring Boot          | 4.2.0   |
| jasypt-spring-boot   | 5.0.0   |
| Maven                | 3.9+    |
| JUnit                | 5 (Jupiter) |

## About Jasypt

* Jasypt provides you with easy unidirectional (digest) and bidirectional encryption techniques.
* Open API for use with any JCE provider, and not only the default Java VM one. Jasypt can be easily used with well-known providers like Bouncy Castle.
* Higher security for your users' passwords.
* Binary encryption support. Jasypt allows the digest and encryption of binaries (byte arrays).
* Number encryption support (BigInteger and BigDecimal, and other numeric types).
* Completely thread-safe.
* Support for encryptor/digester pooling, in order to achieve high performance in multi-processor/multi-core systems.
* Provides both easy, no-configuration encryption tools for users new to encryption, and also highly configurable standard encryption tools, for power-users.
* Seamlessly integrable into a Spring application. All the digesters and encryptors in jasypt are designed to be easily used (instantiated, dependency-injected...) from Spring.
* Provides easy to use CLI (Command Line Interface) tools to allow developers to initialise their encrypted data and include encryption/decryption/digest operations in maintenance tasks or scripts.

## Maven Dependency

```xml
<dependency>
    <groupId>com.github.ulisesbocchio</groupId>
    <artifactId>jasypt-spring-boot-starter</artifactId>
    <version>5.0.0</version>
</dependency>
```

## Configuration

`src/main/resources/application.properties`

```properties
userdemo.name=ENC(aZXVBiaztkANYO4z/wRz0jErRDeafyOC)
jasypt.encryptor.algorithm=PBEWithMD5AndDES
jasypt.encryptor.password=supersecretz
usercity.name=ENC(5YKd5LZVZsYiaQuBZxlxaA==)
jasypt.encryptor.iv-generator-classname=org.jasypt.iv.NoIvGenerator
jasypt.encryptor.key-obtention-iterations=1000
```

Every value wrapped in `ENC(...)` is decrypted automatically at startup:

| Property        | Encrypted value                    | Decrypted value |
|-----------------|------------------------------------|-----------------|
| `userdemo.name` | `aZXVBiaztkANYO4z/wRz0jErRDeafyOC` | `uzumakinaruto` |
| `usercity.name` | `5YKd5LZVZsYiaQuBZxlxaA==`         | `bandung`       |

> **Note:** Since jasypt-spring-boot 3.x the default IV generator is `RandomIvGenerator` (and the default
> algorithm is `PBEWITHHMACSHA512ANDAES_256`). The values above were encrypted with `PBEWithMD5AndDES`
> **without IV**, therefore `jasypt.encryptor.iv-generator-classname=org.jasypt.iv.NoIvGenerator` is required.
> jasypt-spring-boot 6.x also raises the default key obtention iterations from `1000` to `600000`, so
> `jasypt.encryptor.key-obtention-iterations=1000` is pinned to keep existing values readable.

> **Security tip:** Do not commit `jasypt.encryptor.password` in real projects. Pass it at runtime instead, e.g.
> `JASYPT_ENCRYPTOR_PASSWORD=supersecretz` environment variable or `-Djasypt.encryptor.password=supersecretz`.

## Build & Run

Requirements: **JDK 25** and Maven 3.9+.

```shell
# build & run tests
mvn clean verify

# run the application
mvn spring-boot:run
```

Expected output:

```
##############################
Username is --------> uzumakinaruto
Cityname is --------> bandung
##############################
```

## Generate Encrypted Values

### Option 1 — Jasypt CLI

* Download jasypt from http://www.jasypt.org/download.html
* Extract the zip file and go to the `bin` folder.
* Run the commands below:

```shell
./encrypt.sh input="bandung" password="supersecretz" algorithm="PBEWithMD5AndDES" verbose=true
./decrypt.sh input="5YKd5LZVZsYiaQuBZxlxaA==" password="supersecretz" algorithm="PBEWithMD5AndDES" verbose=true
```

### Option 2 — jasypt-maven-plugin

```shell
mvn com.github.ulisesbocchio:jasypt-maven-plugin:5.0.0:encrypt-value \
  -Djasypt.encryptor.password="supersecretz" \
  -Djasypt.encryptor.algorithm="PBEWithMD5AndDES" \
  -Djasypt.encryptor.iv-generator-classname="org.jasypt.iv.NoIvGenerator" \
  -Djasypt.plugin.value="bandung"
```

## CI/CD & Dependency Updates

* **GitHub Actions** — [`.github/workflows/maven.yml`](.github/workflows/maven.yml) builds and tests the project
  with JDK 25 (Temurin) on every push / pull request to `master`.
* **Dependabot** — [`.github/dependabot.yml`](.github/dependabot.yml) checks Maven dependencies and GitHub Actions
  daily (05:00 Asia/Jakarta), grouping related updates (Spring Boot, Jasypt, Maven plugins, GitHub Actions).

## Author

**Hendi Santika** — [s.id/hendisantika](https://s.id/hendisantika) · Telegram [@hendisantika34](https://t.me/hendisantika34)
