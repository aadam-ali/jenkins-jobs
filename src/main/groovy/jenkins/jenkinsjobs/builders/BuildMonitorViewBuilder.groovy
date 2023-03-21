package jenkins.jenkinsjobs.builders

import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

class BuildMonitorViewBuilder {
    String name
    String description
    List<String> jobs = []

    BuildMonitorViewBuilder(String name, String description, List<String> jobs) {
        this.name = name
        this.description = description
        this.jobs = jobs
    }

    View build(DslFactory factory) {
        factory.buildMonitorView(this.name) {
            description(this.description)
            jobs {
                this.jobs.each {
                    name(it)
                }
            }
        }
    }
}