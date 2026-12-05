<template>
  <div v-if="$route.meta.requiresAuth" class="app-layout">

    <Sidebar />

    <main class="main-content">
      <router-view />
    </main>

  </div>

  <router-view v-else />
</template>

<script>
import Sidebar from './components/Sidebar.vue'

export default {
  name: 'App',

  components: {
    Sidebar
  }
}
</script>

<style>

* {
  box-sizing: border-box;
}

html,
body,
#app {
  margin: 0;
  padding: 0;
  width: 100%;
  min-height: 100vh;
}

body {
  font-family: Arial, sans-serif;
  background: #f1f5f9;
  color: #1e293b;
}

button,
input,
select,
textarea {
  font-family: inherit;
}

button {
  transition: background-color 0.2s;
}

.app-layout {
  display: flex;
  min-height: 100vh;
}

.app-layout > .sidebar {
  flex-shrink: 0;
}

.main-content {
  flex: 1;
  min-width: 0;
  background: #f1f5f9;
}

@media (max-width: 768px) {

  .app-layout {
    flex-direction: column;
  }

  .app-layout > .sidebar {
    width: 100%;
    height: auto;
    position: relative;
  }

  .main-content {
    width: 100%;
  }

}

</style>