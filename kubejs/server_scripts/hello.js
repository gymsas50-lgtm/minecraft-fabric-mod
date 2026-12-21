// Live update test: changing this file should be picked up by the Windows updater.
PlayerEvents.loggedIn(event => {
  event.player.tell('KubeJS live scripts are loaded!')
})
PlayerEvents.tick(event => {
  if (event.player.age % 200 === 0) {
    event.player.tell('LIVE UPDATE TEST: GitHub script is running!')
  }
})
