package jenkins.jenkinsjobs.steps

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

class GradleStep implements Step {
    String task

    private GradleStep(String task) {
        this.task = task
    }

    static Step gradleStep(String task) {
        new GradleStep(task)
    }

    def toDsl() {
        return {
            gradle('check')
        }
    }
}