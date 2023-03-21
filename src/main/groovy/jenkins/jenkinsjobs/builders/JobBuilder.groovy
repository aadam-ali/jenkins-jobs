package jenkins.jenkinsjobs.builders

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

import jenkins.jenkinsjobs.steps.Step

class JobBuilder {
  String name
  String description
  List<Step> steps = []

  JobBuilder(String name, String description, List<Step> steps) {
    this.name = name
    this.description = description
    this.steps = steps
  }

  JobBuilder(String name, String description) {
    this.name = name
    this.description = description
  }

  JobBuilder withStep(Step step) {
    this.steps.add(step)
    this
  }

  JobBuilder withSteps(List<Step> steps) {
    this.steps.addAll(steps)
    this
  }

  Job build(DslFactory factory) {
    factory.freeStyleJob(this.name) {
      description(this.description)
      
      this.steps.each {
        steps(it.toDsl())
      }
    }
  }
}
