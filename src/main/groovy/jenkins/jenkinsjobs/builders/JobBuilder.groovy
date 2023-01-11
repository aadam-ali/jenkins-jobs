package jenkins.jenkinsjobs.builders

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

class JobBuilder {
  String name
  String description
  String script = ""

  JobBuilder(String name, String description, String script) {
    this.name = name
    this.description = description
    this.script = script
  }

  JobBuilder(String name, String description) {
    this.name = name
    this.description = description
  }

  JobBuilder withShellStep(String script) {
    this.script = script
    this
  } 

  Job build(DslFactory factory) {
    factory.job(this.name) {
      it.description this.description
      if (this.script != "") {
        steps {
          shell {
            command(this.script)
          }
        }
      }
    }
  }
}

