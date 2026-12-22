// Live test: announce once after this script is loaded.
let liveUpdateTick = 0
ServerEvents.tick(event => {
  liveUpdateTick++
  if (liveUpdateTick === 100) {
    event.server.tell('[ChatGPT] Denis, hello! LIVE UPDATE V3 works!')
  }
})
