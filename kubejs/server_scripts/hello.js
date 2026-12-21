// Live update test for Minecraft 1.20.1 KubeJS.
// This uses a server tick event rather than a player tick event.
let liveUpdateTick = 0
ServerEvents.tick(event => {
  liveUpdateTick++
  if (liveUpdateTick % 200 === 0) {
    event.server.tell('LIVE UPDATE V2: changed while you were playing!')
  }
})
PlayerEvents.loggedIn(event => {
  event.player.tell('KubeJS live scripts are loaded!')
})
