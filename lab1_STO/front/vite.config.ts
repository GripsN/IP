import path from "node:path";

import react from "@vitejs/plugin-react";
import { defineConfig } from "vite";

const currentDir = import.meta.dirname;

export default defineConfig({
    plugins: [react()],
    resolve: {
        alias: {
            "@/app": path.resolve(currentDir, "./src/app"),
            "@/modules": path.resolve(currentDir, "./src/modules"),
            "@/pages": path.resolve(currentDir, "./src/pages"),
            "@/widgets": path.resolve(currentDir, "./src/widgets"),
            "@/shared": path.resolve(currentDir, "./src/shared"),
        },
    },
    build: {
        rollupOptions: {
            output: {
                chunkFileNames: "assets/js/[name]-[hash].js",
                entryFileNames: "assets/js/[name]-[hash].js",
                assetFileNames: "assets/[ext]/[name]-[hash].[ext]",
            },
        },
    },
});
