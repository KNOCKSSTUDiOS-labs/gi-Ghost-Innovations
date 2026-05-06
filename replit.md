# G.I. Platform

G.I. (Global Intelligence) Platform — a React frontend with a TypeScript backend engine and Express API server for a creator/AI management platform.

## Run & Operate

- **Frontend dev**: `cd frontend && npm run dev` (port 5000)
- **Backend dev**: `cd backend && npm run dev` (port 4000)
- **Root platform dev**: `npm run dev` (ts-node-dev, port 3000)
- **Build frontend**: `cd frontend && npm run build`
- **Build root**: `npm run build` (outputs to `dist/`)

## Stack

- **Frontend**: React 18, React Router v6, Vite 8
- **Backend**: Node.js 20, Express, ESM, Nodemon
- **Root Platform**: TypeScript 5, ts-node-dev, custom HTTP engine
- **Runtime**: Node.js 20

## Where things live

- `frontend/` — React + Vite SPA (port 5000)
- `backend/` — Express API server (port 4000)
- `server.ts` — Root platform entry (imports `gi-entry/start`)
- `gi-platform/` — Core platform bootstrap and wiring
- `gi-core/` — Core services (config, logger, storage, access, roles, etc.)
- `gi-engine/` — Engine modules (auth, cache, routing, jobs, etc.)
- `gi-app/` — App-level route definitions
- `gi-router/` — HTTP router implementation
- `frontend/src/` — React app source (pages, components, context, hooks)

## Architecture decisions

- The root TypeScript platform (`server.ts`) is a custom Node.js HTTP engine with no Express dependency; it uses raw `http.createServer` via `gi-core/server`
- The `frontend/` is a standalone React SPA that talks to the `backend/` Express API at `localhost:4000`
- Frontend and backend are decoupled; frontend is deployed as a static site
- `gi-engine/` contains modular engine services (auth, cache, state, etc.) used by the platform layer

## Product

- Dashboard page with system overview
- Creator Tools page
- System diagnostics page
- Sidebar navigation layout

## User preferences

_Populate as you build_

## Gotchas

- Frontend npm install requires `--legacy-peer-deps` due to vite@8 + `@vitejs/plugin-react@4.x` peer conflict
- Vite config must have `host: "0.0.0.0"` and `allowedHosts: true` for Replit proxy to work
- Root platform and backend both use port 3000/4000 respectively; never overlap with frontend port 5000

## Pointers

- Frontend vite config: `frontend/vite.config.js`
- Backend entry: `backend/src/server.js`
- Root platform entry: `server.ts` → `gi-entry/start.ts` → `gi-platform/bootstrap.ts`
