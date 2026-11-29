package android.reagent.domain

interface MonitoringScheduler {

    fun start()

    fun stop()

    fun checkNow()
}