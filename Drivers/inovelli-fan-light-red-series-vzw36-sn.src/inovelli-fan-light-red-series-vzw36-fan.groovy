import groovy.json.JsonOutput

def getDriverDate() { return "2026-12-01" }

metadata {
    definition (name: "Inovelli VZW36 Red Series Canopy Fan", namespace: "InovelliUSA", author: "M.Amber", importUrl: "https://raw.githubusercontent.com/InovelliUSA/Hubitat/master/Drivers/inovelli-fan-light-red-series-vzw36-sn.src/inovelli-fan-light-red-series-vzw36-fan.groovy") {
        capability "Actuator"
        capability "Switch"
        capability "SwitchLevel"
        capability "FanControl"
        capability "Refresh"

        command "setSpeed", [[name:"Fan speed*", type:"ENUM", constraints:["off","low","medium-low","medium","medium-high","high","on","up","down"]]]
        attribute "smartFan", "String"
    }
}

def installed() {
    log.info "${device.displayName} installed (VZW36 fan child)"
    sendEvent(name:"supportedFanSpeeds", value: JsonOutput.toJson(["off","low","medium-low","medium","medium-high","high"]))
}
def updated() { sendEvent(name:"supportedFanSpeeds", value: JsonOutput.toJson(["off","low","medium-low","medium","medium-high","high"])) }
def on() { parent?.componentOn(device) }
def off() { parent?.componentOff(device) }
def setLevel(level, duration=null) { parent?.componentSetLevel(device, level, duration) }
def setSpeed(speed) { parent?.componentSetSpeed(device, speed) }
def cycleSpeed() { parent?.cycleSpeed() }
def refresh() { parent?.componentRefresh(device) }
