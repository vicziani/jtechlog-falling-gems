Falling Gems játék
==================

A Falling Gems egy egyszerű ügyességi és logikai játék. 
Mavennel buildelhető, a letöltést követően az `mvn package` paranccsal 
buildelhető, az elkészült jar állomány `java -jar target/jtechlog-falling-gems-0.0.0-SNAPSHOT.jar`
paranccsal futtatható.

Közvetlenül Mavenből is futtatható az `mvn compile exec:java` paranccsal.

Felhasznált technológiák: Java SE, AWT

## CI/CD

A CI/CD folyamatot GitHub Actions futtatja. Minden commitra lefut egy Maven
build. Tag létrehozásakor release készül, melynek verziószáma a tag neve, ezért
annak meg kell felelnie a [Semantic Versioning](https://semver.org/lang/hu/)
szabályainak (pl. `1.2.3`). A verziószámot a build a
[Maven CI Friendly Versions](https://maven.apache.org/guides/mini/guide-maven-ci-friendly.html)
használatával, paraméterként kapja meg, így a `pom.xml` állományt nem kell
módosítani. A folyamat végén GitHub release jön létre, mely tartalmazza az
elkészült jar állományt.

viczian.istvan a gmail-en