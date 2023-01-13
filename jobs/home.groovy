import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

import jenkins.jenkinsjobs.builders.JobBuilder

import static jenkins.jenkinsjobs.steps.ShellStep.shellStep


new JobBuilder("ignore-job", "This job is to test Job Builders").build(this)

new JobBuilder("hello-job", "This job is to test Job Builders", shellStep("echo hello")).build(this)

new JobBuilder("goodbye-job", "This job is to test Job Builders")
        .withShellStep(shellStep("echo goodbye"))
        .build(this)

new JobBuilder("curl-jobs", "Test curl")
        .withShellStep(shellStep("curl https://raw.githubusercontent.com/Aadam-Ali/jenkins-jobs/master/jobs/home.groovy"))
        .build(this)
