<template>
  <div id="app-container">
    <TheHeader/>
    <router-view />

    <footer class="home-footer">
      <p>Copyright © 2026 </p>
    </footer>
  </div>
</template>

<script setup>
import TheHeader from './components/TheHeader.vue'
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}
</style>
