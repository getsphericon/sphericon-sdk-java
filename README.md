# Sphericon Java SDK

A Java client of Sphericon's external API (`/api`), generated from its OpenAPI document with Kiota.
It targets Java 17.

Generated from Sphericon v0.21.0.

## Install

The library is not on Maven Central yet. Install it into your local Maven repository:

```sh
git clone --depth 1 https://github.com/getsphericon/sphericon-sdk-java.git
mvn -f sphericon-sdk-java/pom.xml install
```

Then add `com.getsphericon:sphericon-sdk`, at the version in its `pom.xml`, as a Maven dependency of
your application.

## Connect

Create an API token in the workspace's **Settings → Developers** and keep it on the server:

```java
import com.getsphericon.Sphericon;

var client = Sphericon.connect(System.getenv("SPHERICON_API_TOKEN"));
var token = client.me().get();
```

The client calls `https://api.sphericon.app`. **If you host Sphericon yourself, give it your
instance's HTTPS API URL**: `/api` on the app's address, or the root of the API's own host if it has
one. Without it your requests, with the data in them, go to `api.sphericon.app`:

```java
import java.net.URI;

var client = Sphericon.connect(token, URI.create("https://crm.example.com/api"));
```

Every request carries `Sphericon-Version`, the API version the client was generated against, so an
instance that upgrades does not change what your server is answered.

## Develop

`mise install` brings the tools, `mise run test` runs the checks and `mise run generate` writes
`src/main/java/com/getsphericon/generated/` again. An operation or a type that is wrong is reported
to [Sphericon](https://github.com/getsphericon/sphericon/issues), whose contract the client is
generated from.