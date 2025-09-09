# Prueba Técnica – FrontEnd (Angular 20 Standalone)

Aplicación **Angular 20** (standalone) que consume la API pública de **GitHub** para:
- Buscar usuarios (input + botón, mínimo 4 caracteres).
- Listar los **10 primeros** resultados con `login` e `id`.
- Navegar al **detalle** por `:login` (avatar, datos básicos).
- Mostrar gráficos:
  - En **búsqueda**: barras con **seguidores** de los 10 primeros resultados.
  - En **detalle**: barras **Seguidores vs Seguidos**.
- Restringir el detalle con un **Guard** si el `score < 30`.
- Mostrar errores con un **componente global** reutilizable.
- “**Volver**” que retorna a la búsqueda **restaurando** el término (`q`).

---

## ⚙️ Stack / Librerías

- **Angular 20** – Standalone components, Angular Router.
- **RxJS** – Observables/Promises.
- **Chart.js + ng2-charts** – Gráficas de barras.
- **Bootstrap 5 + Font Awesome** (por CDN) – estilos e íconos.
- **TypeScript**

> **Nota de versión**: El proyecto usa `NgChartsModule` ⇒ fijar `ng2-charts@4` y `chart.js@^4`.

---

## ✅ Requisitos de la prueba (estado)

- [x] **Input + botón** para buscar usuarios en GitHub.
- [x] **Validación**: texto mínimo **4 caracteres** (se permite el término “doublevpartners” para pruebas).
- [x] **Lista (Top 10)** con `login` e `id` y enlace a `/user/:login`.
- [x] **Detalle** que lee `:login` y muestra avatar + campos básicos.
- [x] **Gráfico de barras** en **búsqueda** con seguidores de los 10 primeros resultados.
- [x] **Gráfico de barras** en **detalle**: Seguidores vs Seguidos.
- [x] **Guard**: bloquea acceso al detalle si `score < 30`, redirige a `/search` con mensaje.
- [x] **Componente global de errores**.
- [x] **“Volver”** a búsqueda **con estado**: se pasa `q` por `queryParams` y se relanza la búsqueda.

---

## 📦 Instalación y ejecución

### Requisitos
- **Node.js** 18.19+ o 20.x
- **Angular CLI** 18/20 (opcional para comandos `ng` globales)

### Pasos
```bash
# 1) Instalar dependencias
npm install

# 2) (Importante) Asegurar versión de gráficos
npm install ng2-charts@4 chart.js@^4

# 3) Levantar en desarrollo
ng serve
# http://localhost:4200
```

---

## 🧭 Estructura relevante

```
src/
 ├─ app/
 │   ├─ app.component.ts          # raíz standalone (RouterOutlet)
 │   ├─ app.routes.ts             # rutas standalone
 │   ├─ guards/
 │   │   └─ user.guard.ts         # canActivate: score >= 30
 │   ├─ services/
 │   │   └─ github.service.ts     # API GitHub (Observable + Promise)
 │   ├─ shared/
 │   │   └─ error-banner/
 │   │      └─ error-banner.component.ts  # banner de errores reutilizable
 │   └─ components/
 │       ├─ search-users/
 │       │   ├─ search-users.component.ts
 │       │   └─ search-users.component.html
 │       └─ user-detail/
 │           ├─ user-detail.component.ts
 │           └─ user-detail.component.html
 └─ main.ts                        # bootstrapApplication(providers...)
```

---

## 🔌 Integraciones y configuración

### API GitHub utilizada
- **Buscar usuarios**  
  `GET https://api.github.com/search/users?q={username}&per_page=10`
- **Detalle de usuario**  
  `GET https://api.github.com/users/{login}`

> La API pública de GitHub tiene **rate-limit** sin autenticación. Si llegas al límite, espera o prueba con otro término de búsqueda.

### Estilos e íconos por CDN
En `src/index.html` (dentro de `<head>`):
```html
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
```

---

## 🧪 Qué se puede probar

1. **Búsqueda**  
   - Ingresar ≥ 4 caracteres (o “doublevpartners”), click en **Buscar**.
   - Ver **Top 10** con `login`/`id`, enlaces a detalle.
   - Ver **gráfico de barras**: seguidores por cada `login` del Top 10.

2. **Detalle**  
   - Entrar a `/user/:login` desde la lista (o manual).
   - Ver avatar, nombre, ubicación, repos.
   - Ver **barras**: Seguidores vs Seguidos.
   - Click en **← Volver** ⇒ regresa a `/search` y **restaura** la búsqueda.

3. **Guard**  
   - Si un usuario tiene `score < 30`, el guard bloquea y redirige a `/search` con mensaje.

---

## 🧩 Decisiones de implementación

- **Standalone Angular**: sin NgModules; cada componente importa sus dependencias.
- **Validación doble**: 
  - HTML: `required + minlength="4"`.
  - TS: verificación programática en `search()` (por si se invoca desde código).
- **Estado de búsqueda**: se pasa `q` por `queryParams` y al volver se relanza `search()`.
- **Gráficos**: 
  - Búsqueda: `forkJoin` para consultar seguidores de los 10 logins y graficarlos.
  - Detalle: datasets “Seguidores”/“Seguidos” en una sola categoría (“Perfil”).
- **Errores**: banner simple (`app-error-banner`) reutilizable.

---

## 🧰 Scripts útiles

```bash
npm start           # alias de ng serve (si lo tienes configurado)
ng serve            # levantar en dev
ng build            # build prod
ng test             # si se agregan tests unitarios
```

---

## 🚨 Troubleshooting

- **No compila `NgChartsModule`**  
  Asegúrate de instalar `ng2-charts@4` y `chart.js@^4`.  
  Si decides usar `ng2-charts@5`, cambia `NgChartsModule` por `BaseChartDirective` en los componentes.

- **Error de rate-limit GitHub**  
  Espera unos minutos o prueba con otro término de búsqueda.

- **El “Volver” no restaura búsqueda**  
  Verifica que al navegar a detalle se envía `q` en `queryParams` y que `SearchUsersComponent` lee `q` y ejecuta `search()` en el `constructor`.
  
---

## 📄 Licencia
Uso educativo/entrega de prueba técnica.