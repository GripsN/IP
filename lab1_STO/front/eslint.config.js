import css from "@eslint/css";
import js from "@eslint/js";
import json from "@eslint/json";
import eslintConfigPrettier from "eslint-config-prettier/flat";
import importx, { flatConfigs as importConfigs } from "eslint-plugin-import-x";
import reactPlugin from "eslint-plugin-react";
import reactHooks from "eslint-plugin-react-hooks";
import { reactRefresh } from "eslint-plugin-react-refresh";
import unicorn from "eslint-plugin-unicorn";
import { defineConfig, globalIgnores } from "eslint/config";
import globals from "globals";
import { plugin as tseslint, configs as tseslintconfig } from "typescript-eslint";

export default defineConfig([
    globalIgnores(["dist", "package-lock.json"]),
    {
        files: ["**/*.{ts,tsx}"],
        extends: [
            js.configs.recommended,
            tseslintconfig.recommended,
            reactPlugin.configs.flat.recommended,
            reactPlugin.configs.flat["jsx-runtime"],
            reactHooks.configs.flat.recommended,
            reactRefresh.configs.vite,
            importConfigs.recommended,
            importConfigs.typescript,
            unicorn.configs.recommended,
        ],
        plugins: {
            tseslint,
            importx,
            reactPlugin,
        },
        settings: {
            react: {
                version: "19",
            },
        },
        languageOptions: {
            ecmaVersion: 2020,
            globals: globals.browser,
        },
        rules: {
            "unicorn/better-regex": "error",
            "unicorn/prevent-abbreviations": "off",
            "unicorn/filename-case": "off",
            "unicorn/no-null": "off",
            "unicorn/consistent-function-scoping": "off",
            "importx/no-unresolved": "off",
            "importx/no-duplicates": "warn",
            "importx/order": [
                "warn",
                {
                    groups: ["builtin", "external", "internal"],
                    "newlines-between": "always",
                },
            ],
            "tseslint/no-unused-vars": ["error", { argsIgnorePattern: "^_" }],
            "no-unused-vars": "off",
            "prefer-const": "error",
            "no-var": "error",
        },
    },
    {
        files: ["**/*.json"],
        plugins: { json },
        language: "json/json",
        extends: [json.configs.recommended],
    },
    {
        files: ["**/*.jsonc"],
        plugins: { json },
        language: "json/jsonc",
        extends: [json.configs.recommended],
    },
    {
        files: ["**/*.css"],
        plugins: { css },
        language: "css/css",
        extends: [css.configs.recommended],
        rules: {
            "css/no-invalid-properties": ["error", { allowUnknownVariables: true }],
        },
    },
    eslintConfigPrettier,
]);
