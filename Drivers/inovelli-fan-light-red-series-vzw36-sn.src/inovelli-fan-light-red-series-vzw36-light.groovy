def getDriverDate() { return "2026-12-01" }

metadata {
    definition (name: "Inovelli VZW36 Red Series Canopy Light", namespace: "InovelliUSA", author: "E.Maycock", importUrl: "https://raw.githubusercontent.com/InovelliUSA/Hubitat/master/Drivers/inovelli-fan-light-red-series-vzw36-sn.src/inovelli-fan-light-red-series-vzw36-light.groovy") {
        capability "Actuator"
        capability "Switch"
        capability "SwitchLevel"
        capability "ChangeLevel"
        capability "Refresh"

        command "on"
        command "off"
        command "setLevel", [[name:"Level*", type:"NUMBER", description:"0-100"], [name:"Duration", type:"NUMBER", description:"Transition duration in seconds"]]
    }
}

def installed() { log.info "${device.displayName} installed (VZW36 light child)" }
def on() { parent?.componentOn(device) }
def off() { parent?.componentOff(device) }
def setLevel(level, duration=null) { parent?.componentSetLevel(device, level, duration) }
def startLevelChange(direction) { parent?.componentStartLevelChange(device, direction) }
def stopLevelChange() { parent?.componentStopLevelChange(device) }
def refresh() { parent?.componentRefresh(device) }
