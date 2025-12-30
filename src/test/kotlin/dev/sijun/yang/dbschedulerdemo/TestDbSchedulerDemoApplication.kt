package dev.sijun.yang.dbschedulerdemo

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<DbSchedulerDemoApplication>().with(TestcontainersConfiguration::class).run(*args)
}
