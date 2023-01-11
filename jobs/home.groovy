import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

import jenkins.jenkinsjobs.builders.JobBuilder


new JobBuilder("ignore-job", "This job is to test Job Builders").build(this)

new JobBuilder("hello-job", "This job is to test Job Builders", "echo hello").build(this)

new JobBuilder("goodbye-job", "This job is to test Job Builders")
        .withShellStep("echo goodbye")
        .build(this)

new JobBuilder("curl-jobs", "Test curl")
        .withShellStep("curl https://raw.githubusercontent.com/Aadam-Ali/jenkins-jobs/master/jobs/home.groovy")
        .build(this)