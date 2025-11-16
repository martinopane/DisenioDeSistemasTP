<script setup>
import { onMounted } from 'vue';
import { handleCallback, getUser } from '../auth/authService';
import { useRouter } from 'vue-router';

const router = useRouter();

onMounted(async () => {
  try {
    const user = await handleCallback();
    console.log('Usuario retornado por handleCallback:', user);
    if (user) {
      window.dispatchEvent(new CustomEvent('user-loaded', { detail: user }));
      router.replace('/');
    } else {
      router.replace('/');
    }
  } catch (e) {
    console.error('Error en callback OIDC', e);
    router.replace('/');
  }
});
</script>