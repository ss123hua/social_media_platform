import { useRouter } from 'vue-router';

export function useNav() {
    const router = useRouter();

    const goTo = (path) => {
        router.push(path);
    };

    const goBack = () => {
        router.back();
    };

    return { goTo, goBack };
}