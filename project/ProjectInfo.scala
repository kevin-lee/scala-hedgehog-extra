import sbt.*
import org.portablescala.sbtplatformdeps.PlatformDepsPlugin.autoImport.*
import sbtcrossproject.CrossProject
import SbtProjectInfo.{ProjectName, commonWarts}
import just.semver.SemVer
import extras.scala.io.syntax.color.*

object ProjectInfo {

  object props {
    val Org = "io.kevinlee"

    val GitHubUsername = "kevin-lee"

    val ProjectName = "hedgehog-extra"
    val RepoName    = "scala-" + ProjectName

    val CodeRepoName = RepoName

    val Scala2Version = "2.13.18"
    val Scala3Version = "3.3.7"

    val ProjectScalaVersion = Scala3Version
    //    val ProjectScalaVersion = Scala2Version
    val CrossScalaVersions  =
      Seq(
        Scala3Version,
        Scala2Version,
        "2.12.21",
      ).distinct

    val Licenses = List("MIT" -> url("http://opensource.org/licenses/MIT"))

    val removeDottyIncompatible: ModuleID => Boolean =
      m =>
        m.name == "wartremover" ||
    //          m.name == "ammonite" ||
          m.name == "kind-projector" ||
          m.name == "better-monadic-for" ||
          m.name == "mdoc"

    val HedgehogVersion = "0.16.0"

    val RefinedVersion = "0.11.4"

    val Refined4sVersion = "1.21.0"

    val IncludeTest = "compile->compile;test->test"

    val isScala3IncompatibleScalacOption: String => Boolean =
      _.startsWith("-P:wartremover")

  }

  object libs {
    lazy val hedgehogLibs = Def.setting(
      Seq(
        "qa.hedgehog" %%% "hedgehog-core"   % props.HedgehogVersion,
        "qa.hedgehog" %%% "hedgehog-runner" % props.HedgehogVersion
      )
    )

    lazy val refined4sCore = Def.setting {
      "io.kevinlee" %%% "refined4s-core" % props.Refined4sVersion
    }
    lazy val refined4sCats = Def.setting {
      "io.kevinlee" %%% "refined4s-cats" % props.Refined4sVersion
    }

    lazy val hedgehogLibsForTesting =
      Def.setting(
        Seq(
          "qa.hedgehog" %%% "hedgehog-sbt" % props.HedgehogVersion
        ).map(_ % Test)
      )
  }
}
