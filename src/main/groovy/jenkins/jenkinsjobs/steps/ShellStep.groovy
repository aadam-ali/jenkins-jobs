package jenkins.jenkinsjobs.steps

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

class ShellStep implements Step {
    String script

    private ShellStep(String script) {
        this.script = script
    }

    static Step shellStep(String script) {
        new ShellStep(script)
    }

    Closure toDsl() {
        return {
            shell {
                command(this.script)
            }
        }
    }
}
