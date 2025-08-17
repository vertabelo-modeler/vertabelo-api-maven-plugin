Vertabelo API Maven plugin
========================================================================

A maven plugin to download XML and SQL from Vertabelo.

How to
------------------------------------------------------------------------

Add it to your pom.xml:

```xml
 <build>
        <plugins>
          <plugin>
            <groupId>com.vertabelo.maven</groupId>
            <artifactId>vertabelo-maven-plugin</artifactId>
            <version>1.1.0</version>
            <configuration>
                <apiToken>${env.VERTABELO_API_TOKEN}</apiToken>
                <modelId>modelId</modelId>
                <destSQLFile>model.sql</destSQLFile>
                <destXMLFile>model.xml</destXMLFile>
            </configuration>
          </plugin>
        </plugins>
    </build>
```

Parameters description:

1. `destSQLFILE` - destination where SQL file will be written
2. `destXMLFile` - destination where XML file will be written
3. `apiToken` - API token generated in Vertabelo, more here: http://www.vertabelo.com/blog/documentation/vertabelo-api
4. `modelId` = model's gid, more here: http://www.vertabelo.com/blog/documentation/vertabelo-api
5. `modelTag` = model's tag, more here: http://www.vertabelo.com/blog/documentation/vertabelo-api

### Tasks:
```bash
mvn com.vertabelo.maven:vertabelo-maven-plugin:vertabeloSQL
```

```bash
mvn com.vertabelo.maven:vertabelo-maven-plugin:vertabeloXML
```
