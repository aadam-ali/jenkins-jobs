package jenkins.jenkinsjobs.builders

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

import jenkins.jenkinsjobs.steps.Step

class JobBuilder {
  String name
  String description
  Step script = null

  JobBuilder(String name, String description, Step script) {
    this.name = name
    this.description = description
    this.script = script
  }

  JobBuilder(String name, String description) {
    this.name = name
    this.description = description
  }

  JobBuilder withShellStep(Step script) {
    this.script = script
    this
  } 

  Job build(DslFactory factory) {
    factory.freeStyleJob(this.name) {
      it.description this.description
      
      if (this.script) {
        steps(this.script.toDsl())
      }
    }
  }
}
