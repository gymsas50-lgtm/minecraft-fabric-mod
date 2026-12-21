// Hot-reload test. Run /reload in a singleplayer world after replacing this file.
PlayerEvents.loggedIn(event => {
  event.player.tell('KubeJS live scripts are loaded!')
})
