<template>
  <div id="app">
    <header>
      <h1>
        <span @click="$router.push({ name:'notes' })">Notes App</span>
      </h1>
    </header>
    <router-view />
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
#app {
  max-width: 1100px;
  margin: 2rem auto;
}
header {
  border-bottom: 1px solid rgba(0,0,0,0.4);
  margin-bottom: 2rem;
}
h1 span {
  cursor: pointer;
}
</style>