<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" isELIgnored="true" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Smylive Clinic — Paleta A·Z·U·L</title>
    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- Google Fonts: Fredoka (tipografía redondeada gomita) y Plus Jakarta Sans -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Fredoka:wght@600;700&family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap" rel="stylesheet">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        azul: {
                            A: '#BBE5F1', // Columna A: Azul Celeste Claro (Paz y frescura)
                            Z: '#30D5C8', // Columna Z: Azul Turquesa Vivo (Energía creativa / Gomita)
                            U: '#000F89', // Columna U: Azul Cobalto Puro (Fuerza y estructura)
                            L: '#0B1F3F', // Columna L: Azul Oscuro Medianoche (Formalidad y elegancia)
                        }
                    },
                    fontFamily: {
                        display: ['"Fredoka"', 'sans-serif'],
                        sans: ['"Plus Jakarta Sans"', 'sans-serif'],
                    }
                }
            }
        }
    </script>

    <style>
        * {
            box-sizing: border-box;
            user-select: none;
            -webkit-user-select: none;
        }

        html, body {
            margin: 0;
            padding: 0;
            width: 100%;
            height: 100%;
            overflow: hidden;
            background-color: #BBE5F1;
            color: #0B1F3F;
            font-family: 'Plus Jakarta Sans', sans-serif;
        }

        /* Escenario principal con iluminación radial suave en #BBE5F1 */
        .smylive-stage {
            background: 
                radial-gradient(ellipse 75% 58% at 53% 45%, rgba(255, 255, 255, 0.78) 0%, rgba(187, 229, 241, 0.86) 58%, #BBE5F1 100%);
            box-shadow: 
                0 25px 70px -15px rgba(11, 31, 63, 0.14),
                inset 0 0 0 1px rgba(255, 255, 255, 0.95);
        }

        /* Línea sutil de horizonte para el piso reflectante */
        .floor-horizon {
            background: linear-gradient(180deg, rgba(255,255,255,0) 0%, rgba(255,255,255,0.42) 48%, rgba(187,229,241,0.65) 100%);
        }

        /* Tipografía gigante 3D de fondo "Smy" "live" */
        .giant-brand-type {
            font-family: 'Fredoka', sans-serif;
            font-weight: 700;
            line-height: 0.85;
            letter-spacing: -0.03em;
            filter: drop-shadow(0 18px 26px rgba(0, 15, 137, 0.08)) drop-shadow(0 4px 6px rgba(11, 31, 63, 0.05));
        }

        /* Pestaña blanca central superior (Notch de Smylive) */
        .top-notch {
            background: rgba(255, 255, 255, 0.96);
            border-radius: 0 0 28px 28px;
            box-shadow: 0 10px 28px -8px rgba(11, 31, 63, 0.09);
        }

        /* Pestaña blanca central inferior */
        .bottom-notch {
            background: rgba(255, 255, 255, 0.96);
            border-radius: 26px 26px 0 0;
            box-shadow: 0 -8px 24px -6px rgba(11, 31, 63, 0.08);
        }

        /* Botón principal de gomita (#30D5C8 con labio 3D en #000F89) */
        .gummy-cta-btn {
            background: linear-gradient(180deg, #4CF0E3 0%, #30D5C8 65%, #20B8AC 100%);
            color: #0B1F3F;
            box-shadow: 
                0 12px 24px -6px rgba(0, 15, 137, 0.28),
                0 5px 0 0 #000F89,
                inset 0 3px 4px rgba(255, 255, 255, 0.8),
                inset 0 -3px 6px rgba(0, 15, 137, 0.22);
            transition: all 0.2s cubic-bezier(0.34, 1.56, 0.64, 1);
        }

        .gummy-cta-btn:hover {
            transform: translateY(-2px) scale(1.03);
            box-shadow: 
                0 16px 30px -6px rgba(0, 15, 137, 0.34),
                0 6px 0 0 #000F89,
                inset 0 3px 5px rgba(255, 255, 255, 0.9);
        }

        .gummy-cta-btn:active {
            transform: translateY(3px) scale(0.98);
            box-shadow: 
                0 5px 12px -3px rgba(0, 15, 137, 0.25),
                0 2px 0 0 #000F89;
        }

        /* Píldoras inferiores de estado */
        .status-pill {
            background: rgba(255, 255, 255, 0.86);
            backdrop-filter: blur(8px);
            border: 1.5px solid rgba(11, 31, 63, 0.11);
            box-shadow: 0 4px 12px rgba(11, 31, 63, 0.04);
        }

        /* Botones inferiores derechos (Tooth Fairy / Slap it) */
        .fun-outline-btn {
            background: rgba(187, 229, 241, 0.45);
            border: 1.8px solid #0B1F3F;
            color: #0B1F3F;
            transition: all 0.2s cubic-bezier(0.34, 1.56, 0.64, 1);
        }

        .fun-outline-btn:hover {
            background: #30D5C8;
            border-color: #000F89;
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(0, 15, 137, 0.16);
        }

        .fun-outline-btn:active {
            transform: scale(0.95);
        }
    </style>
</head>
<body class="w-screen h-screen p-2 sm:p-4 flex items-center justify-center bg-[#BBE5F1]">

    <!-- Flecha circular izquierda -->
    <button onclick="cycleCameraAngle(-1)" title="Girar vista"
        class="hidden md:flex fixed left-1.5 lg:left-2.5 top-1/2 -translate-y-1/2 z-40 w-12 h-12 rounded-full bg-[#BBE5F1]/90 hover:bg-[#30D5C8] text-[#0B1F3F] border border-[#0B1F3F]/20 shadow-md items-center justify-center transition duration-200 hover:scale-105">
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18"></path>
        </svg>
    </button>

    <!-- Flecha circular derecha -->
    <button onclick="cycleCameraAngle(1)" title="Girar vista"
        class="hidden md:flex fixed right-1.5 lg:right-2.5 top-1/2 -translate-y-1/2 z-40 w-12 h-12 rounded-full bg-[#BBE5F1]/90 hover:bg-[#30D5C8] text-[#0B1F3F] border border-[#0B1F3F]/20 shadow-md items-center justify-center transition duration-200 hover:scale-105">
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"></path>
        </svg>
    </button>

    <!-- MARCO PRINCIPAL REDONDEADO CON BORDE BLANCO -->
    <main class="smylive-stage relative w-full h-full max-w-[1600px] rounded-[32px] sm:rounded-[42px] border-[8px] sm:border-[10px] border-white/95 overflow-hidden flex flex-col justify-between">

        <!-- Horizonte reflectante del estudio -->
        <div class="floor-horizon pointer-events-none absolute inset-x-0 bottom-0 h-[36%] z-0"></div>

        <!-- 1. BARRA SUPERIOR (Paleta A-Z-U-L | Notch Central "Smylive" | How it's made, ES, Sonido) -->
        <header class="relative z-30 flex items-start justify-between px-5 sm:px-10 pt-0">
            
            <!-- Píldora discreta de confirmación de Paleta A-Z-U-L -->
            <div class="pt-4 hidden sm:flex items-center">
                <button onclick="togglePaletteCard()" class="flex items-center gap-1.5 px-3.5 py-1.5 rounded-full bg-white/85 hover:bg-white border border-[#0B1F3F]/10 shadow-sm transition text-xs font-bold text-[#0B1F3F]">
                    <span class="w-3 h-3 rounded-full bg-[#BBE5F1] border border-[#0B1F3F]/30"></span>
                    <span class="w-3 h-3 rounded-full bg-[#30D5C8]"></span>
                    <span class="w-3 h-3 rounded-full bg-[#000F89]"></span>
                    <span class="w-3 h-3 rounded-full bg-[#0B1F3F]"></span>
                    <span class="ml-1">Paleta A·Z·U·L</span>
                </button>
            </div>

            <!-- Pestaña Blanca Superior Central: Logo Smylive -->
            <div class="top-notch mx-auto px-10 sm:px-14 py-2.5 sm:py-3.5 flex items-center justify-center">
                <a href="#" onclick="slapMouth(); return false;" class="font-display text-2xl sm:text-[29px] font-bold tracking-tight text-[#0B1F3F] flex items-center">
                    <span>Sm</span><span class="text-[#30D5C8]">y</span><span>live</span>
                </a>
            </div>

            <!-- Controles Superiores Derechos -->
            <div class="pt-3.5 flex items-center gap-2.5 sm:gap-3.5">
                <button onclick="togglePaletteCard()" id="howMadeBtn" class="text-xs sm:text-[14px] font-bold text-[#0B1F3F]/80 hover:text-[#000F89] transition px-2 py-1">
                    How it's made
                </button>

                <button id="langToggleBtn" onclick="toggleLanguage()" title="Cambiar idioma ES / EN"
                    class="w-10 h-10 rounded-full bg-white/95 hover:bg-[#30D5C8] text-[#0B1F3F] font-bold text-xs shadow-sm border border-[#0B1F3F]/10 flex items-center justify-center transition">
                    ES
                </button>

                <button id="soundToggleBtn" onclick="toggleSound()" title="Activar/Desactivar sonidos"
                    class="w-10 h-10 rounded-full bg-white/95 hover:bg-[#30D5C8] text-[#0B1F3F] shadow-sm border border-[#0B1F3F]/10 flex items-center justify-center transition">
                    <svg id="soundOnIcon" class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24">
                        <path d="M3 9v6h4l5 5V4L7 9H3zm13.5 3c0-1.77-1.02-3.29-2.5-4.03v8.05c1.48-.73 2.5-2.25 2.5-4.02zM14 3.23v2.06c2.89.86 5 3.54 5 6.71s-2.11 5.85-5 6.71v2.06c4.01-.91 7-4.49 7-8.77s-2.99-7.86-7-8.77z"/>
                    </svg>
                    <svg id="soundOffIcon" class="w-4 h-4 hidden text-[#000F89]" fill="currentColor" viewBox="0 0 24 24">
                        <path d="M16.5 12c0-1.77-1.02-3.29-2.5-4.03v2.21l2.45 2.45c.03-.2.05-.41.05-.63zm2.5 0c0 .94-.2 1.82-.54 2.64l1.51 1.51C20.63 14.91 21 13.5 21 12c0-4.28-2.99-7.86-7-8.77v2.06c2.89.86 5 3.54 5 6.71zM4.27 3L3 4.27 7.73 9H3v6h4l5 5v-6.73l4.25 4.25c-.67.52-1.42.93-2.25 1.18v2.06c1.38-.31 2.63-.95 3.69-1.81L19.73 21 21 19.73l-9-9L4.27 3zM12 4L9.91 6.09 12 8.18V4z"/>
                    </svg>
                </button>
            </div>
        </header>

        <!-- 2. TIPOGRAFÍA GIGANTE DE FONDO ("Smy" "clinic." "live") -->
        <div class="pointer-events-none absolute inset-x-0 top-[9%] sm:top-[10%] z-0 flex flex-col items-center justify-center select-none px-6">
            <div class="w-full max-w-[1260px] relative flex items-center justify-between">
                <!-- "Smy" a la izquierda con la 'y' en Turquesa Vivo #30D5C8 -->
                <div class="giant-brand-type text-[17vw] sm:text-[150px] lg:text-[205px] xl:text-[225px] flex items-center">
                    <span class="text-white">Sm</span><span class="text-[#30D5C8]">y</span>
                </div>

                <!-- "clinic." arriba al centro -->
                <div id="bgClinicWord" class="font-display text-2xl sm:text-3xl lg:text-[38px] font-semibold text-white drop-shadow-sm absolute left-1/2 -translate-x-1/2 -top-3 sm:top-2">
                    clinic.
                </div>

                <!-- "live" a la derecha -->
                <div class="giant-brand-type text-[17vw] sm:text-[150px] lg:text-[205px] xl:text-[225px] text-white">
                    live
                </div>
            </div>
        </div>

        <!-- 3. LIENZO CENTRAL DE LA BOCA 3D GIGANTE DE GOMITA Y PINZAS CON OJITOS -->
        <div class="absolute inset-0 z-10">
            <canvas id="mouthStageCanvas" class="w-full h-full block cursor-grab active:cursor-grabbing"></canvas>
        </div>

        <!-- 4. BLOQUE IZQUIERDO: "Pull teeth. Feel amazing." + Botón "Pull a tooth" -->
        <div class="relative z-20 pointer-events-none my-auto px-6 sm:px-12 lg:px-16 max-w-md pt-10">
            <div class="pointer-events-auto space-y-4 sm:space-y-5">
                <h1 id="heroTitle" class="font-display text-3xl sm:text-4xl lg:text-[44px] font-bold text-[#0B1F3F] leading-[1.08] tracking-tight">
                    Pull teeth.<br>Feel amazing.
                </h1>
                <p id="heroSubtitle" class="text-xs sm:text-[14.5px] leading-relaxed text-[#0B1F3F]/75 font-medium max-w-[285px]">
                    A dental clinic made of gummy. Every tooth really comes out, and nothing here hurts.
                </p>
                <div class="pt-1 flex flex-wrap items-center gap-3">
                    <button id="heroCtaBtn" onclick="pullRandomToothWithPliers()" class="gummy-cta-btn px-9 py-3.5 rounded-full font-display font-bold text-base sm:text-[18px] tracking-wide">
                        Pull a tooth
                    </button>
                    <a id="systemAccessBtn" href="<%= request.getContextPath() %>/menu.jsp" class="fun-outline-btn inline-flex items-center justify-center rounded-full px-6 py-3 font-display font-bold text-base">
                        Ingresar al Sistema
                    </a>
                </div>
            </div>
        </div>

        <!-- 5. BARRA INFERIOR (Píldoras de estado, Descuento, Flecha y Botones Tooth Fairy / Slap it) -->
        <footer class="relative z-30 px-5 sm:px-10 pb-3 flex flex-wrap items-end justify-between gap-4">
            
            <!-- Izquierda: 3 Cavities | 0/10 Pulled | 0% off -->
            <div class="flex items-center gap-2 sm:gap-2.5 flex-wrap">
                <button onclick="cleanNextCavity()" title="Haz clic aquí o sobre una caries para limpiarla"
                    class="status-pill px-4 py-1.5 rounded-full text-xs sm:text-[13px] font-medium text-[#0B1F3F] hover:border-[#30D5C8] hover:bg-white transition flex items-center gap-1.5">
                    <span class="w-2 h-2 rounded-full bg-[#000F89]"></span>
                    <span><strong id="cavitiesCount" class="font-extrabold">3</strong> <span id="cavitiesLabel">Cavities</span></span>
                </button>

                <div class="status-pill px-4 py-1.5 rounded-full text-xs sm:text-[13px] font-medium text-[#0B1F3F]">
                    <strong id="pulledCount" class="font-extrabold">0/10</strong> <span id="pulledLabel">Pulled</span>
                </div>

                <div id="discountBadge" class="status-pill px-4 py-1.5 rounded-full text-xs sm:text-[13px] font-medium text-[#0B1F3F] transition-all">
                    <strong id="discountCount" class="font-extrabold text-[#000F89]">0%</strong> <span id="discountLabel">off</span>
                </div>
            </div>

            <!-- Centro: Regla de descuento + Notch Blanco central -->
            <div class="flex flex-col items-center mx-auto lg:absolute lg:left-1/2 lg:-translate-x-1/2 lg:bottom-0">
                <p id="promoRuleText" class="text-[11px] sm:text-xs font-medium text-[#0B1F3F]/65 mb-2 text-center">
                    Drill the cavities: 5% off. Pull 10 teeth: 10% off.
                </p>
                <button onclick="slapMouth()" title="Hacer rebotar la boca de gomita"
                    class="bottom-notch px-7 py-2.5 flex items-center justify-center text-[#0B1F3F] hover:text-[#30D5C8] transition">
                    <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.2" d="M19 14l-7 7m0 0l-7-7m7 7V3"></path>
                    </svg>
                </button>
            </div>

            <!-- Derecha: More fun | Tooth Fairy | Slap it -->
            <div class="flex items-center gap-2 sm:gap-2.5">
                <span id="moreFunLabel" class="text-xs sm:text-[13px] font-bold text-[#0B1F3F] mr-1 hidden sm:inline">
                    More fun
                </span>
                <button id="toothFairyBtn" onclick="triggerToothFairy()" class="fun-outline-btn px-4 sm:px-5 py-1.5 rounded-full text-xs sm:text-[13px] font-bold">
                    Tooth Fairy
                </button>
                <button id="slapItBtn" onclick="slapMouth()" class="fun-outline-btn px-4 sm:px-5 py-1.5 rounded-full text-xs sm:text-[13px] font-bold">
                    Slap it
                </button>
            </div>

        </footer>

        <!-- TARJETA FLOTANTE DE LA PALETA A-Z-U-L (Opcional al pulsar el botón superior) -->
        <div id="palettePopover" class="hidden absolute top-16 left-6 sm:left-10 z-50 w-80 sm:w-96 p-5 rounded-3xl bg-[#0B1F3F]/95 text-[#BBE5F1] border-2 border-[#30D5C8] shadow-2xl backdrop-blur-md">
            <div class="flex items-center justify-between mb-3">
                <span class="text-xs font-bold tracking-wider uppercase text-[#30D5C8]">Paleta Aplicada A·Z·U·L</span>
                <button onclick="togglePaletteCard()" class="text-xs font-bold px-2 py-1 rounded-lg bg-[#000F89] text-white hover:bg-[#30D5C8] hover:text-[#0B1F3F]">✕</button>
            </div>
            <div class="grid grid-cols-2 gap-2.5 text-xs">
                <div class="p-2.5 rounded-xl bg-[#BBE5F1] text-[#0B1F3F]">
                    <div class="font-extrabold">A · #BBE5F1</div>
                    <div class="opacity-80 text-[11px]">Azul Celeste Claro</div>
                </div>
                <div class="p-2.5 rounded-xl bg-[#30D5C8] text-[#0B1F3F]">
                    <div class="font-extrabold">Z · #30D5C8</div>
                    <div class="opacity-80 text-[11px]">Azul Turquesa Vivo</div>
                </div>
                <div class="p-2.5 rounded-xl bg-[#000F89] text-white border border-[#30D5C8]/40">
                    <div class="font-extrabold text-[#30D5C8]">U · #000F89</div>
                    <div class="opacity-85 text-[11px]">Azul Cobalto Puro</div>
                </div>
                <div class="p-2.5 rounded-xl bg-[#0B1F3F] text-white border border-[#BBE5F1]/30">
                    <div class="font-extrabold text-[#30D5C8]">L · #0B1F3F</div>
                    <div class="opacity-85 text-[11px]">Azul Medianoche</div>
                </div>
            </div>
        </div>

    </main>

    <!-- TOAST DE NOTIFICACIÓN -->
    <div id="toastBox" class="fixed top-6 left-1/2 -translate-x-1/2 z-50 transform -translate-y-20 opacity-0 pointer-events-none transition-all duration-300">
        <div class="px-5 py-2 rounded-full bg-[#0B1F3F] border-2 border-[#30D5C8] text-[#BBE5F1] shadow-xl flex items-center gap-2 text-xs sm:text-sm font-bold">
            <span class="w-2.5 h-2.5 rounded-full bg-[#30D5C8] animate-ping"></span>
            <span id="toastMessage">Smylive</span>
        </div>
    </div>

    <!-- =====================================================================
         MOTOR 3D EN PERSPECTIVA 3/4 DE LA BOCA GIGANTE DE GOMITA (SMYLIVE)
         ===================================================================== -->
    <script>
        /* ---------------------------------------------------------------------
           1. AUDIO SINTETIZADO DE GOMITA (POP, DRILL, FAIRY, SLAP)
           --------------------------------------------------------------------- */
        let soundEnabled = true;
        let audioCtx = null;

        function getAudioContext() {
            if (!audioCtx) {
                const AudioContextClass = window.AudioContext || window.webkitAudioContext;
                if (AudioContextClass) audioCtx = new AudioContextClass();
            }
            if (audioCtx && audioCtx.state === 'suspended') {
                audioCtx.resume();
            }
            return audioCtx;
        }

        function playGummySound(type) {
            if (!soundEnabled) return;
            const ctxA = getAudioContext();
            if (!ctxA) return;
            const now = ctxA.currentTime;

            if (type === 'pop') {
                const osc = ctxA.createOscillator();
                const gain = ctxA.createGain();
                osc.type = 'sine';
                osc.frequency.setValueAtTime(180, now);
                osc.frequency.exponentialRampToValueAtTime(720, now + 0.085);
                osc.frequency.exponentialRampToValueAtTime(230, now + 0.19);
                gain.gain.setValueAtTime(0.38, now);
                gain.gain.exponentialRampToValueAtTime(0.001, now + 0.2);
                osc.connect(gain);
                gain.connect(ctxA.destination);
                osc.start(now);
                osc.stop(now + 0.21);
            } else if (type === 'slap') {
                const osc = ctxA.createOscillator();
                const gain = ctxA.createGain();
                osc.type = 'triangle';
                osc.frequency.setValueAtTime(155, now);
                osc.frequency.exponentialRampToValueAtTime(52, now + 0.14);
                osc.frequency.exponentialRampToValueAtTime(118, now + 0.27);
                gain.gain.setValueAtTime(0.42, now);
                gain.gain.exponentialRampToValueAtTime(0.001, now + 0.29);
                osc.connect(gain);
                gain.connect(ctxA.destination);
                osc.start(now);
                osc.stop(now + 0.3);
            } else if (type === 'drill') {
                const osc = ctxA.createOscillator();
                const gain = ctxA.createGain();
                osc.type = 'sawtooth';
                osc.frequency.setValueAtTime(540, now);
                osc.frequency.linearRampToValueAtTime(920, now + 0.15);
                gain.gain.setValueAtTime(0.16, now);
                gain.gain.exponentialRampToValueAtTime(0.001, now + 0.17);
                osc.connect(gain);
                gain.connect(ctxA.destination);
                osc.start(now);
                osc.stop(now + 0.18);
            } else if (type === 'fairy') {
                [523.25, 659.25, 783.99, 1046.5].forEach((freq, idx) => {
                    const osc = ctxA.createOscillator();
                    const gain = ctxA.createGain();
                    osc.type = 'sine';
                    osc.frequency.setValueAtTime(freq, now + idx * 0.055);
                    gain.gain.setValueAtTime(0.2, now + idx * 0.055);
                    gain.gain.exponentialRampToValueAtTime(0.001, now + idx * 0.055 + 0.24);
                    osc.connect(gain);
                    gain.connect(ctxA.destination);
                    osc.start(now + idx * 0.055);
                    osc.stop(now + idx * 0.055 + 0.25);
                });
            }
        }

        function toggleSound() {
            soundEnabled = !soundEnabled;
            document.getElementById('soundOnIcon').classList.toggle('hidden', !soundEnabled);
            document.getElementById('soundOffIcon').classList.toggle('hidden', soundEnabled);
            showToast(soundEnabled ? 'Sound ON' : 'Muted');
        }

        function togglePaletteCard() {
            document.getElementById('palettePopover').classList.toggle('hidden');
        }

        /* ---------------------------------------------------------------------
           2. IDIOMA ES / EN
           --------------------------------------------------------------------- */
        let currentLang = 'es';
        const I18N = {
            en: {
                btnLabel: 'ES',
                howMade: "How it's made",
                clinic: 'clinic.',
                heroTitle: 'Pull teeth.<br>Feel amazing.',
                heroSubtitle: 'A dental clinic made of gummy. Every tooth really comes out, and nothing here hurts.',
                heroCta: 'Pull a tooth',
                systemAccess: 'Enter the System',
                cavities: 'Cavities',
                pulled: 'Pulled',
                off: 'off',
                promoRule: 'Drill the cavities: 5% off. Pull 10 teeth: 10% off.',
                moreFun: 'More fun',
                toothFairy: 'Tooth Fairy',
                slapIt: 'Slap it'
            },
            es: {
                btnLabel: 'EN',
                howMade: 'Paleta A·Z·U·L',
                clinic: 'clínica.',
                heroTitle: 'Saca dientes.<br>Siéntete increíble.',
                heroSubtitle: 'Una clínica dental hecha de gomita. Cada diente sale de verdad y aquí nada duele.',
                heroCta: 'Saca un diente',
                systemAccess: 'Ingresar al Sistema',
                cavities: 'Caries',
                pulled: 'Sacados',
                off: 'dto.',
                promoRule: 'Limpia las caries: 5% dto. Saca 10 dientes: 10% dto.',
                moreFun: 'Más diversión',
                toothFairy: 'Hada Mágica',
                slapIt: 'Golpéala'
            }
        };

        function toggleLanguage() {
            currentLang = currentLang === 'en' ? 'es' : 'en';
            applyLanguage();
        }

        function applyLanguage() {
            const t = I18N[currentLang];
            document.documentElement.lang = currentLang;
            document.getElementById('langToggleBtn').textContent = t.btnLabel;
            document.getElementById('howMadeBtn').textContent = t.howMade;
            document.getElementById('bgClinicWord').textContent = t.clinic;
            document.getElementById('heroTitle').innerHTML = t.heroTitle;
            document.getElementById('heroSubtitle').textContent = t.heroSubtitle;
            document.getElementById('heroCtaBtn').textContent = t.heroCta;
            document.getElementById('systemAccessBtn').textContent = t.systemAccess;
            document.getElementById('cavitiesLabel').textContent = t.cavities;
            document.getElementById('pulledLabel').textContent = t.pulled;
            document.getElementById('discountLabel').textContent = t.off;
            document.getElementById('promoRuleText').textContent = t.promoRule;
            document.getElementById('moreFunLabel').textContent = t.moreFun;
            document.getElementById('toothFairyBtn').textContent = t.toothFairy;
            document.getElementById('slapItBtn').textContent = t.slapIt;
        }

        /* ---------------------------------------------------------------------
           3. ESCULTURA 3D GIGANTE DE LA BOCA DE GOMITA EN PERSPECTIVA 3/4
           --------------------------------------------------------------------- */
        const canvas = document.getElementById('mouthStageCanvas');
        const ctx = canvas.getContext('2d');

        // Colores oficiales de las 4 columnas A-Z-U-L
        const AZUL = {
            A: '#BBE5F1', // Celeste Claro
            Z: '#30D5C8', // Turquesa Vivo
            U: '#000F89', // Azul Cobalto Puro
            L: '#0B1F3F'  // Azul Medianoche
        };

        let cw = 0, ch = 0;
        let mouthCenter = { x: 0, y: 0, scale: 1 };

        // Física elástica global de la boca
        let mouthSpring = {
            x: 0, y: 0,
            vx: 0, vy: 0,
            rot: -0.04, // Ligera inclinación 3/4 natural como en la foto
            baseRot: -0.04,
            vrot: 0,
            openFactor: 1,
            vOpen: 0,
            squashX: 1,
            squashY: 1
        };

        // Pinzas de gomita con ojitos (asomándose arriba a la derecha de la encía superior como en la segunda foto, o siguiendo al cursor)
        let pliers = {
            homeX: 0, homeY: 0,
            x: 0, y: 0,
            vx: 0, vy: 0,
            angle: 0.22,
            targetTooth: null,
            autoPullPhase: 0
        };

        let pointer = { x: 0, y: 0, down: false, active: false };
        let draggedTooth = null;
        let teeth = [];
        let sparkles = [];
        let wetDroplets = [];

        let cavitiesRemaining = 3;
        let totalTeethPulled = 0;

        function resizeStage() {
            const rect = canvas.parentElement.getBoundingClientRect();
            cw = rect.width;
            ch = rect.height;
            const dpr = Math.min(window.devicePixelRatio || 1, 2);
            canvas.width = cw * dpr;
            canvas.height = ch * dpr;
            ctx.setTransform(dpr, 0, 0, dpr, 0, 0);

            // Posición central imponente y ESCALA MUCHO MÁS GRANDE como en la foto original
            mouthCenter.x = cw * (cw < 768 ? 0.54 : 0.505);
            mouthCenter.y = ch * (cw < 768 ? 0.59 : 0.575);
            mouthCenter.scale = Math.min(cw / 1280, ch / 800) * (cw < 768 ? 1.38 : 1.62);

            // Pinzas asomándose por la esquina superior derecha de la encía como en tu 2da imagen (image_b71ee1.png)
            pliers.homeX = mouthCenter.x + 112 * mouthCenter.scale;
            pliers.homeY = mouthCenter.y - 168 * mouthCenter.scale;
            if (!pointer.active) {
                pliers.x = pliers.homeX;
                pliers.y = pliers.homeY;
            }

            if (teeth.length === 0) {
                buildSculptedTeeth();
                buildWetDroplets();
            } else {
                updateTeethAnchors();
            }
        }

        // Pequeñas gotitas brillantes en la superficie de la encía como en la foto
        function buildWetDroplets() {
            wetDroplets = [
                { x: -95, y: -118, r: 2.4 },
                { x: -35, y: -146, r: 2.0 },
                { x: 42,  y: -158, r: 2.8 },
                { x: 105, y: -125, r: 2.2 },
                { x: -136, y: -20, r: 2.5 },
                { x: -115, y: 112, r: 2.6 },
                { x: -45, y: 148, r: 2.2 },
                { x: 38,  y: 145, r: 2.8 },
                { x: 96,  y: 122, r: 2.1 }
            ];
        }

        // Construir los 16 dientes en arco 3/4 con perspectiva y muelas posteriores (igual a la foto)
        function buildSculptedTeeth() {
            teeth = [];

            // Arco superior en perspectiva 3/4 (de izquierda a derecha, más los molares derechos que entran en profundidad)
            const upperArch = [
                { rx: -94, ry: -32, w: 28, h: 32, rot: -0.24, z: 0.88, layer: 1, hasCavity: false },
                { rx: -74, ry: -50, w: 32, h: 36, rot: -0.18, z: 0.94, layer: 2, hasCavity: true  }, // Caries arriba izq (exactamente como en la foto)
                { rx: -46, ry: -66, w: 34, h: 39, rot: -0.12, z: 0.98, layer: 2, hasCavity: false },
                { rx: -14, ry: -78, w: 38, h: 44, rot: -0.07, z: 1.02, layer: 3, hasCavity: false }, // Incisivo central izq
                { rx:  24, ry: -84, w: 40, h: 45, rot: -0.03, z: 1.04, layer: 3, hasCavity: false }, // Incisivo central der
                { rx:  60, ry: -82, w: 35, h: 41, rot:  0.04, z: 1.00, layer: 3, hasCavity: false },
                { rx:  88, ry: -74, w: 30, h: 36, rot:  0.12, z: 0.94, layer: 2, hasCavity: false },
                { rx: 104, ry: -60, w: 26, h: 30, rot:  0.18, z: 0.86, layer: 1, hasCavity: false }, // Molar superior en escorzo
                { rx:  94, ry: -44, w: 24, h: 27, rot:  0.22, z: 0.80, layer: 0, hasCavity: false }  // Molar interno fondo
            ];

            // Arco inferior en perspectiva 3/4 (con curva profunda hacia adentro a la derecha como en la foto)
            const lowerArch = [
                { rx: -92, ry:  40, w: 26, h: 28, rot:  0.22, z: 0.86, layer: 1, hasCavity: false },
                { rx: -80, ry:  58, w: 29, h: 31, rot:  0.16, z: 0.92, layer: 2, hasCavity: false },
                { rx: -64, ry:  76, w: 32, h: 34, rot:  0.10, z: 0.97, layer: 3, hasCavity: true  }, // Caries abajo izq (como en la foto)
                { rx: -38, ry:  90, w: 31, h: 36, rot:  0.04, z: 1.00, layer: 3, hasCavity: false },
                { rx:  -6, ry:  96, w: 33, h: 38, rot: -0.01, z: 1.03, layer: 3, hasCavity: false }, // Incisivo inferior central
                { rx:  28, ry:  94, w: 33, h: 38, rot: -0.06, z: 1.02, layer: 3, hasCavity: false },
                { rx:  58, ry:  84, w: 31, h: 36, rot: -0.12, z: 0.98, layer: 3, hasCavity: false },
                { rx:  80, ry:  68, w: 29, h: 32, rot: -0.18, z: 0.92, layer: 2, hasCavity: false },
                { rx:  88, ry:  48, w: 28, h: 30, rot: -0.22, z: 0.87, layer: 1, hasCavity: true  }, // Caries abajo der (como en la foto)
                { rx:  78, ry:  28, w: 25, h: 27, rot: -0.26, z: 0.81, layer: 0, hasCavity: false }  // Molar fondo derecho
            ];

            upperArch.forEach((cfg, i) => teeth.push(createToothItem('upper', i, cfg)));
            lowerArch.forEach((cfg, i) => teeth.push(createToothItem('lower', i + 20, cfg)));

            updateTeethAnchors();
            recalcGameHUD();
        }

        function createToothItem(jaw, id, cfg) {
            return {
                id,
                jaw,
                rx: cfg.rx,
                ry: cfg.ry,
                baseW: cfg.w,
                baseH: cfg.h,
                depthScale: cfg.z,
                layer: cfg.layer,
                hasCavity: cfg.hasCavity,
                homeX: 0,
                homeY: 0,
                x: 0,
                y: 0,
                vx: 0,
                vy: 0,
                angle: cfg.rot,
                baseAngle: cfg.rot,
                vAngle: 0,
                attached: true,
                scale: 1,
                regrowTimer: 0
            };
        }

        function updateTeethAnchors() {
            const s = mouthCenter.scale;
            const mx = mouthCenter.x + mouthSpring.x;
            const my = mouthCenter.y + mouthSpring.y;
            const cosR = Math.cos(mouthSpring.rot);
            const sinR = Math.sin(mouthSpring.rot);

            teeth.forEach(t => {
                const jawShift = t.jaw === 'upper'
                    ? -14 * (mouthSpring.openFactor - 1)
                    :  14 * (mouthSpring.openFactor - 1);

                const lx = t.rx * s * mouthSpring.squashX;
                const ly = (t.ry + jawShift) * s * mouthSpring.squashY;

                t.homeX = mx + (lx * cosR - ly * sinR);
                t.homeY = my + (lx * sinR + ly * cosR);

                if (t.attached && draggedTooth !== t) {
                    t.x += (t.homeX - t.x) * 0.38;
                    t.y += (t.homeY - t.y) * 0.38;
                }
            });
        }

        /* ---------------------------------------------------------------------
           4. MECÁNICAS DE JUEGO: SACAR DIENTES, LIMPIAR CARIES, HADA, SLAP IT
           --------------------------------------------------------------------- */
        function recalcGameHUD() {
            cavitiesRemaining = teeth.filter(t => t.hasCavity).length;
            document.getElementById('cavitiesCount').textContent = cavitiesRemaining;
            document.getElementById('pulledCount').textContent = `${Math.min(10, totalTeethPulled)}/10`;

            let discount = 0;
            if (cavitiesRemaining === 0) discount += 5;
            if (totalTeethPulled >= 10) discount += 10;

            document.getElementById('discountCount').textContent = `${discount}%`;
        }

        function spawnGummyBurst(x, y, count = 18) {
            for (let i = 0; i < count; i++) {
                const a = (Math.PI * 2 * i) / count + (Math.random() - 0.5) * 0.4;
                const sp = 2.5 + Math.random() * 7;
                sparkles.push({
                    x, y,
                    vx: Math.cos(a) * sp,
                    vy: Math.sin(a) * sp - 1.8,
                    r: 3.5 + Math.random() * 5.5,
                    color: i % 3 === 0 ? '#FFFFFF' : (i % 2 === 0 ? AZUL.Z : AZUL.U),
                    alpha: 1
                });
            }
        }

        function popToothOut(t, impulseX = 0, impulseY = 0) {
            if (!t || !t.attached) return;
            t.attached = false;
            t.vx = impulseX || (Math.random() - 0.5) * 11;
            t.vy = impulseY || (t.jaw === 'upper' ? 8 : -10);
            t.vAngle = (Math.random() - 0.5) * 0.34;
            t.regrowTimer = 200;

            // Rebote elástico en toda la boca
            mouthSpring.vx += t.vx * 0.48;
            mouthSpring.vy += t.vy * 0.48;
            mouthSpring.vrot += (Math.random() - 0.5) * 0.08;
            mouthSpring.vOpen += 0.16;

            totalTeethPulled++;
            recalcGameHUD();
            playGummySound('pop');
            spawnGummyBurst(t.x, t.y, 24);
        }

        function pullRandomToothWithPliers() {
            const frontTeeth = teeth.filter(t => t.attached && t.layer >= 2);
            const pool = frontTeeth.length > 0 ? frontTeeth : teeth.filter(t => t.attached);
            if (pool.length === 0) {
                triggerToothFairy();
                return;
            }
            const chosen = pool[Math.floor(Math.random() * pool.length)];
            pliers.targetTooth = chosen;
            pliers.autoPullPhase = 1;
        }

        function cleanNextCavity() {
            const cavTooth = teeth.find(t => t.hasCavity);
            if (!cavTooth) {
                showToast(currentLang === 'es' ? '¡0 Caries! +5% dto. activo' : '0 Cavities! +5% off unlocked');
                return;
            }
            cavTooth.hasCavity = false;
            cavTooth.scale = 1.38;
            mouthSpring.vy -= 5;
            playGummySound('drill');
            spawnGummyBurst(cavTooth.x, cavTooth.y, 22);
            recalcGameHUD();
            showToast(
                cavitiesRemaining === 0
                    ? (currentLang === 'es' ? '¡Todas las caries limpias! +5% dto.' : 'All cavities drilled! +5% off!')
                    : (currentLang === 'es' ? '¡Caries eliminada!' : 'Cavity drilled clean!')
            );
        }

        function triggerToothFairy() {
            playGummySound('fairy');
            // Restaurar dientes y también regenerar caries si ya se habían limpiado todas y quiere seguir jugando
            teeth.forEach((t, i) => {
                t.attached = true;
                t.x = t.homeX;
                t.y = t.homeY;
                t.vx = 0;
                t.vy = t.jaw === 'upper' ? 6 : -6;
                t.scale = 0.2;
                setTimeout(() => spawnGummyBurst(t.homeX, t.homeY, 7), i * 28);
            });
            mouthSpring.vOpen += 0.2;
            recalcGameHUD();
            showToast(currentLang === 'es' ? '✨ ¡El Hada regeneró todos los dientes!' : '✨ Tooth Fairy restored all teeth!');
        }

        function slapMouth() {
            playGummySound('slap');
            const dir = Math.random() > 0.5 ? 1 : -1;
            mouthSpring.vx += dir * 32;
            mouthSpring.vy -= 12;
            mouthSpring.vrot += dir * 0.17;
            mouthSpring.vOpen += 0.26;

            teeth.forEach(t => {
                if (t.attached) {
                    t.vx += dir * (9 + Math.random() * 6);
                    t.vy += (Math.random() - 0.5) * 9;
                }
            });
            spawnGummyBurst(mouthCenter.x, mouthCenter.y, 18);
        }

        let anglePreset = 0;
        function cycleCameraAngle(step) {
            anglePreset = (anglePreset + step + 3) % 3;
            const angles = [-0.04, -0.11, 0.04];
            mouthSpring.baseRot = angles[anglePreset];
            slapMouth();
        }

        /* ---------------------------------------------------------------------
           5. INTERACCIÓN DIRECTA CON MOUSE Y PANTALLA TÁCTIL
           --------------------------------------------------------------------- */
        function getStagePos(e) {
            const rect = canvas.getBoundingClientRect();
            const clientX = e.touches ? e.touches[0].clientX : e.clientX;
            const clientY = e.touches ? e.touches[0].clientY : e.clientY;
            return { x: clientX - rect.left, y: clientY - rect.top };
        }

        canvas.addEventListener('mousedown', onPointerDown);
        window.addEventListener('mousemove', onPointerMove);
        window.addEventListener('mouseup', onPointerUp);

        canvas.addEventListener('touchstart', onPointerDown, { passive: false });
        window.addEventListener('touchmove', onPointerMove, { passive: false });
        window.addEventListener('touchend', onPointerUp);

        function onPointerDown(e) {
            const pos = getStagePos(e);
            pointer.x = pos.x;
            pointer.y = pos.y;
            pointer.down = true;
            pointer.active = true;

            const s = mouthCenter.scale;

            // Buscar primero en los dientes frontales (layer más alto)
            const sorted = [...teeth].sort((a, b) => b.layer - a.layer);
            for (let i = 0; i < sorted.length; i++) {
                const t = sorted[i];
                if (!t.attached) continue;
                const d = Math.hypot(pos.x - t.x, pos.y - t.y);
                if (d < t.baseW * s * 0.72) {
                    draggedTooth = t;
                    t.clickedAt = performance.now();
                    if (e.cancelable) e.preventDefault();
                    return;
                }
            }

            // Si toca la encía o lengua, rebota como gelatina
            const distMouth = Math.hypot(pos.x - mouthCenter.x, pos.y - mouthCenter.y);
            if (distMouth < 190 * s) {
                mouthSpring.vx += (pos.x - mouthCenter.x) * 0.11;
                mouthSpring.vy += (pos.y - mouthCenter.y) * 0.11;
                mouthSpring.vOpen += 0.14;
                playGummySound('slap');
            }
        }

        function onPointerMove(e) {
            const pos = getStagePos(e);
            pointer.x = pos.x;
            pointer.y = pos.y;
            pointer.active = true;
            if (draggedTooth && pointer.down && e.cancelable) {
                e.preventDefault();
            }
        }

        function onPointerUp() {
            if (draggedTooth) {
                const elapsed = performance.now() - (draggedTooth.clickedAt || 0);
                const pulledDist = Math.hypot(draggedTooth.x - draggedTooth.homeX, draggedTooth.y - draggedTooth.homeY);
                if (elapsed < 250 && pulledDist < 24 && draggedTooth.hasCavity) {
                    draggedTooth.hasCavity = false;
                    draggedTooth.scale = 1.38;
                    playGummySound('drill');
                    spawnGummyBurst(draggedTooth.x, draggedTooth.y, 20);
                    recalcGameHUD();
                    showToast(currentLang === 'es' ? '¡Caries eliminada!' : 'Cavity drilled!');
                }
            }
            pointer.down = false;
            draggedTooth = null;
        }

        /* ---------------------------------------------------------------------
           6. DIBUJO 3D DE ALTA DEFINICIÓN (SOMBRA, REFLEJO, BOCA 3/4, LENGUA, PINZAS)
           --------------------------------------------------------------------- */
        function drawFloorShadowAndReflection(mx, my, s) {
            ctx.save();

            // Sombra proyectada hacia la izquierda (como en la imagen de referencia)
            const leftShadow = ctx.createRadialGradient(
                mx - 105 * s, my + 148 * s, 15 * s,
                mx - 65 * s,  my + 152 * s, 210 * s
            );
            leftShadow.addColorStop(0, 'rgba(0, 15, 137, 0.22)');
            leftShadow.addColorStop(0.5, 'rgba(11, 31, 63, 0.10)');
            leftShadow.addColorStop(1, 'rgba(187, 229, 241, 0)');
            ctx.fillStyle = leftShadow;
            ctx.beginPath();
            ctx.ellipse(mx - 60 * s, my + 152 * s, 215 * s, 44 * s, -0.05, 0, Math.PI * 2);
            ctx.fill();

            // Reflejo espejo de la barbilla de gomita en el piso brillante (igual que en la foto)
            const mirrorGrad = ctx.createLinearGradient(mx, my + 145 * s, mx, my + 265 * s);
            mirrorGrad.addColorStop(0, 'rgba(48, 213, 200, 0.36)');
            mirrorGrad.addColorStop(0.45, 'rgba(0, 15, 137, 0.12)');
            mirrorGrad.addColorStop(1, 'rgba(187, 229, 241, 0)');
            ctx.fillStyle = mirrorGrad;
            ctx.beginPath();
            ctx.moveTo(mx - 132 * s, my + 150 * s);
            ctx.bezierCurveTo(mx - 135 * s, my + 255 * s, mx + 128 * s, my + 255 * s, mx + 122 * s, my + 148 * s);
            ctx.closePath();
            ctx.fill();

            ctx.restore();
        }

        // Parte interna posterior de la boca (garganta, úvula, pilares y lengua 3D)
        function drawMouthInteriorAndTongue(s, openY) {
            // 1. CAVIDAD PROFUNDA DE LA GARGANTA (#0B1F3F a #000F89)
            ctx.save();
            const throatGrad = ctx.createRadialGradient(-22 * s, -8 * s, 14 * s, 0, 5 * s, 148 * s);
            throatGrad.addColorStop(0, '#0B1F3F');
            throatGrad.addColorStop(0.62, '#000F89');
            throatGrad.addColorStop(1, '#0F5C7E');

            ctx.fillStyle = throatGrad;
            ctx.beginPath();
            ctx.moveTo(-118 * s, -62 * s * openY);
            ctx.bezierCurveTo(-132 * s, 20 * s, -122 * s, 95 * s * openY, -10 * s, 102 * s * openY);
            ctx.bezierCurveTo(95 * s, 98 * s * openY, 114 * s, 25 * s, 102 * s, -68 * s * openY);
            ctx.closePath();
            ctx.fill();

            // Campanilla / Úvula 3D colgando arriba a la izquierda (igual que en la foto)
            const uvGrad = ctx.createLinearGradient(-32 * s, -68 * s, -18 * s, -18 * s);
            uvGrad.addColorStop(0, '#000F89');
            uvGrad.addColorStop(0.55, '#198E99');
            uvGrad.addColorStop(1, '#30D5C8');
            ctx.fillStyle = uvGrad;
            ctx.beginPath();
            ctx.ellipse(-26 * s, -36 * s * openY, 12 * s, 25 * s, 0.08, 0, Math.PI * 2);
            ctx.fill();

            // Brillo húmedo en la úvula
            ctx.fillStyle = 'rgba(187, 229, 241, 0.65)';
            ctx.beginPath();
            ctx.ellipse(-29 * s, -32 * s * openY, 3 * s, 7 * s, 0.08, 0, Math.PI * 2);
            ctx.fill();
            ctx.restore();

            // 2. PILARES LATERALES DE LA MANDÍBULA EN PERSPECTIVA 3/4
            ctx.save();
            // Pilar izquierdo (más ancho y cercano a cámara, como en la foto)
            const leftWallGrad = ctx.createLinearGradient(-158 * s, -70 * s, -82 * s, 80 * s);
            leftWallGrad.addColorStop(0, '#5BF0E4');
            leftWallGrad.addColorStop(0.35, '#30D5C8');
            leftWallGrad.addColorStop(0.8, '#0D6986');
            leftWallGrad.addColorStop(1, '#000F89');
            ctx.fillStyle = leftWallGrad;
            ctx.beginPath();
            ctx.moveTo(-148 * s, -86 * s * openY);
            ctx.bezierCurveTo(-158 * s, -10 * s, -155 * s, 75 * s, -138 * s, 118 * s * openY);
            ctx.lineTo(-92 * s, 96 * s * openY);
            ctx.bezierCurveTo(-102 * s, 30 * s, -104 * s, -25 * s, -94 * s, -66 * s * openY);
            ctx.closePath();
            ctx.fill();

            // Brillo vertical húmedo en el pilar izquierdo
            ctx.fillStyle = 'rgba(255, 255, 255, 0.48)';
            ctx.beginPath();
            ctx.ellipse(-132 * s, 15 * s, 7 * s, 58 * s, -0.04, 0, Math.PI * 2);
            ctx.fill();

            // Pilar derecho (más lejano en perspectiva 3/4)
            const rightWallGrad = ctx.createLinearGradient(68 * s, -70 * s, 122 * s, 70 * s);
            rightWallGrad.addColorStop(0, '#000F89');
            rightWallGrad.addColorStop(0.55, '#198E99');
            rightWallGrad.addColorStop(1, '#30D5C8');
            ctx.fillStyle = rightWallGrad;
            ctx.beginPath();
            ctx.moveTo(78 * s, -74 * s * openY);
            ctx.bezierCurveTo(88 * s, -10 * s, 86 * s, 45 * s, 74 * s, 82 * s * openY);
            ctx.lineTo(108 * s, 68 * s * openY);
            ctx.bezierCurveTo(116 * s, 15 * s, 118 * s, -30 * s, 110 * s, -76 * s * openY);
            ctx.closePath();
            ctx.fill();
            ctx.restore();

            // 3. LENGUA 3D VOLUMINOSA Y BRILLANTE (exactamente como en la foto)
            ctx.save();
            const tBounce = Math.sin(performance.now() * 0.004) * 3.5 * s;

            // Sombra debajo de la lengua
            ctx.fillStyle = 'rgba(11, 31, 63, 0.45)';
            ctx.beginPath();
            ctx.ellipse(-2 * s, 48 * s + tBounce, 74 * s, 42 * s, 0.14, 0, Math.PI * 2);
            ctx.fill();

            // Cuerpo principal de la lengua en gomita #30D5C8 con subsurface #BBE5F1 y sombra #000F89
            const tongueGrad = ctx.createRadialGradient(-16 * s, 16 * s + tBounce, 10 * s, -4 * s, 36 * s + tBounce, 88 * s);
            tongueGrad.addColorStop(0, '#BBE5F1');
            tongueGrad.addColorStop(0.28, '#48EDE0');
            tongueGrad.addColorStop(0.65, '#30D5C8');
            tongueGrad.addColorStop(0.9, '#0F6B88');
            tongueGrad.addColorStop(1, '#000F89');

            ctx.fillStyle = tongueGrad;
            ctx.beginPath();
            ctx.moveTo(-68 * s, 26 * s + tBounce);
            ctx.bezierCurveTo(-74 * s, -12 * s + tBounce, 12 * s, -16 * s + tBounce, 52 * s, 16 * s + tBounce);
            ctx.bezierCurveTo(78 * s, 38 * s + tBounce, 56 * s, 78 * s + tBounce, 2 * s, 78 * s + tBounce);
            ctx.bezierCurveTo(-52 * s, 78 * s + tBounce, -72 * s, 50 * s + tBounce, -68 * s, 26 * s + tBounce);
            ctx.closePath();
            ctx.fill();

            // Surco central anatómico de la lengua
            ctx.strokeStyle = 'rgba(0, 15, 137, 0.26)';
            ctx.lineWidth = 3.5 * s;
            ctx.lineCap = 'round';
            ctx.beginPath();
            ctx.moveTo(-24 * s, 2 * s + tBounce);
            ctx.quadraticCurveTo(-2 * s, 24 * s + tBounce, 18 * s, 48 * s + tBounce);
            ctx.stroke();

            // Brillo húmedo especular en la punta y lomo de la lengua
            ctx.fillStyle = 'rgba(255, 255, 255, 0.72)';
            ctx.beginPath();
            ctx.ellipse(-18 * s, 22 * s + tBounce, 16 * s, 6.5 * s, 0.25, 0, Math.PI * 2);
            ctx.fill();

            ctx.fillStyle = 'rgba(255, 255, 255, 0.55)';
            ctx.beginPath();
            ctx.ellipse(22 * s, 54 * s + tBounce, 22 * s, 6 * s, -0.2, 0, Math.PI * 2);
            ctx.fill();
            ctx.restore();
        }

        // Encías 3D superior e inferior con festoneado gingival y reflejos líquidos (como en la foto)
        function drawSculptedGumsFront(s, openY) {
            // 1. ENCÍA SUPERIOR 3D (Arco diagonal elevado hacia la derecha como en la foto)
            ctx.save();
            const upShift = -14 * s * (openY - 1);

            const upperGumGrad = ctx.createLinearGradient(-40 * s, -175 * s + upShift, 20 * s, -45 * s + upShift);
            upperGumGrad.addColorStop(0, '#8CF5EC');
            upperGumGrad.addColorStop(0.28, '#30D5C8');
            upperGumGrad.addColorStop(0.76, '#148B96');
            upperGumGrad.addColorStop(1, '#000F89');

            ctx.fillStyle = upperGumGrad;
            ctx.beginPath();
            // Borde inferior festoneado que abraza los dientes superiores
            ctx.moveTo(-144 * s, -62 * s + upShift);
            // Curva superior voluminosa de gomita en perspectiva 3/4
            ctx.bezierCurveTo(-152 * s, -142 * s + upShift, -55 * s, -172 * s + upShift, 42 * s, -176 * s + upShift);
            ctx.bezierCurveTo(118 * s, -178 * s + upShift, 146 * s, -124 * s + upShift, 126 * s, -64 * s + upShift);
            // Arco interior gingival superior
            ctx.bezierCurveTo(85 * s, -104 * s + upShift, -65 * s, -96 * s + upShift, -144 * s, -62 * s + upShift);
            ctx.closePath();
            ctx.fill();

            // Gran reflejo blanco brillante a lo largo del lomo superior de la encía
            ctx.fillStyle = 'rgba(255, 255, 255, 0.68)';
            ctx.beginPath();
            ctx.ellipse(-4 * s, -138 * s + upShift, 96 * s, 15 * s, -0.14, 0, Math.PI * 2);
            ctx.fill();

            // Segundo reflejo húmedo sobre los alvéolos dentales superiores
            ctx.fillStyle = 'rgba(187, 229, 241, 0.55)';
            ctx.beginPath();
            ctx.ellipse(12 * s, -108 * s + upShift, 78 * s, 9 * s, -0.12, 0, Math.PI * 2);
            ctx.fill();
            ctx.restore();

            // 2. ENCÍA INFERIOR 3D (Base gruesa, redondeada y ultra brillante como en la foto)
            ctx.save();
            const lowShift = 14 * s * (openY - 1);

            const lowerGumGrad = ctx.createLinearGradient(0, 68 * s + lowShift, 0, 178 * s + lowShift);
            lowerGumGrad.addColorStop(0, '#148B96');
            lowerGumGrad.addColorStop(0.26, '#30D5C8');
            lowerGumGrad.addColorStop(0.68, '#22B8AC');
            lowerGumGrad.addColorStop(1, '#000F89');

            ctx.fillStyle = lowerGumGrad;
            ctx.beginPath();
            ctx.moveTo(-138 * s, 68 * s + lowShift);
            // Borde interior que abraza los dientes inferiores
            ctx.bezierCurveTo(-65 * s, 118 * s + lowShift, 55 * s, 116 * s + lowShift, 108 * s, 64 * s + lowShift);
            // Base inferior redonda y gruesa
            ctx.bezierCurveTo(132 * s, 146 * s + lowShift, 75 * s, 176 * s + lowShift, -8 * s, 176 * s + lowShift);
            ctx.bezierCurveTo(-96 * s, 176 * s + lowShift, -148 * s, 138 * s + lowShift, -138 * s, 68 * s + lowShift);
            ctx.closePath();
            ctx.fill();

            // Reflejo especular principal en la barbilla de la encía inferior
            ctx.fillStyle = 'rgba(255, 255, 255, 0.66)';
            ctx.beginPath();
            ctx.ellipse(-6 * s, 138 * s + lowShift, 84 * s, 14 * s, 0.04, 0, Math.PI * 2);
            ctx.fill();

            ctx.fillStyle = 'rgba(187, 229, 241, 0.5)';
            ctx.beginPath();
            ctx.ellipse(-18 * s, 156 * s + lowShift, 52 * s, 6 * s, 0.05, 0, Math.PI * 2);
            ctx.fill();

            // Gotitas húmedas brillantes repartidas por toda la encía (como en la foto original)
            wetDroplets.forEach(d => {
                ctx.fillStyle = 'rgba(255, 255, 255, 0.78)';
                ctx.beginPath();
                ctx.ellipse(d.x * s, d.y * s, d.r * s * 1.3, d.r * s * 0.85, -0.25, 0, Math.PI * 2);
                ctx.fill();
            });

            ctx.restore();
        }

        // Dibujar cada diente 3D con volumen traslúcido, hebras elásticas al jalar y caries detalladas
        function drawSingleTooth(t, s) {
            // Si el diente se está estirando, dibujar los resortes/hebras de gomita (#30D5C8)
            if (t.attached) {
                const stretch = Math.hypot(t.x - t.homeX, t.y - t.homeY);
                if (stretch > 3) {
                    ctx.save();
                    ctx.strokeStyle = AZUL.Z;
                    ctx.lineCap = 'round';
                    const thick = Math.max(2.5, (13 - stretch * 0.065) * s);
                    ctx.lineWidth = thick;
                    ctx.beginPath();
                    ctx.moveTo(t.homeX - 7 * s, t.homeY);
                    ctx.quadraticCurveTo((t.homeX + t.x) / 2, (t.homeY + t.y) / 2, t.x - 4 * s, t.y);
                    ctx.moveTo(t.homeX + 7 * s, t.homeY);
                    ctx.quadraticCurveTo((t.homeX + t.x) / 2, (t.homeY + t.y) / 2, t.x + 4 * s, t.y);
                    ctx.stroke();
                    ctx.restore();
                }
            }

            ctx.save();
            ctx.translate(t.x, t.y);
            ctx.rotate(t.angle + (t.attached ? mouthSpring.rot : 0));
            const totalScale = s * t.depthScale * t.scale;
            ctx.scale(totalScale, totalScale);

            const w = t.baseW;
            const h = t.baseH;

            // Sombra de contacto entre dientes
            ctx.shadowColor = 'rgba(0, 15, 137, 0.28)';
            ctx.shadowBlur = 9;
            ctx.shadowOffsetY = t.jaw === 'upper' ? 3 : -3;

            // Gradiente de esmalte de gomita traslúcida (Blanco + #BBE5F1 + raíz #30D5C8)
            const toothGrad = ctx.createLinearGradient(0, -h / 2, 0, h / 2);
            if (t.jaw === 'upper') {
                toothGrad.addColorStop(0, '#30D5C8');
                toothGrad.addColorStop(0.18, '#BBE5F1');
                toothGrad.addColorStop(0.50, '#F7FDFF');
                toothGrad.addColorStop(1, '#FFFFFF');
            } else {
                toothGrad.addColorStop(0, '#FFFFFF');
                toothGrad.addColorStop(0.50, '#F7FDFF');
                toothGrad.addColorStop(0.82, '#BBE5F1');
                toothGrad.addColorStop(1, '#30D5C8');
            }

            ctx.fillStyle = toothGrad;
            ctx.strokeStyle = 'rgba(187, 229, 241, 0.92)';
            ctx.lineWidth = 1.4;

            // Forma anatómica redondeada del diente
            ctx.beginPath();
            if (t.jaw === 'upper') {
                ctx.roundRect(-w / 2, -h / 2, w, h, [9, 9, 13, 13]);
            } else {
                ctx.roundRect(-w / 2, -h / 2, w, h, [13, 13, 9, 9]);
            }
            ctx.fill();
            ctx.stroke();

            // Brillo especular lateral en el esmalte del diente
            ctx.shadowBlur = 0;
            ctx.fillStyle = 'rgba(255, 255, 255, 0.9)';
            ctx.beginPath();
            ctx.ellipse(-w * 0.23, 0, 3.6, h * 0.3, -0.08, 0, Math.PI * 2);
            ctx.fill();

            // Si tiene una de las 3 caries (cráter orgánico con brillo húmedo como en la foto)
            if (t.hasCavity) {
                ctx.fillStyle = AZUL.L;
                ctx.strokeStyle = AZUL.U;
                ctx.lineWidth = 1.6;
                ctx.beginPath();
                ctx.arc(1.5, 1.5, 5.2, 0, Math.PI * 2);
                ctx.arc(-3.5, 3.8, 3.8, 0, Math.PI * 2);
                ctx.arc(3.2, 5.8, 3.4, 0, Math.PI * 2);
                ctx.fill();
                ctx.stroke();

                // Puntitos de reflejo húmedo sobre la caries (idéntico a la foto)
                ctx.fillStyle = '#FFFFFF';
                ctx.beginPath();
                ctx.arc(-1, 1, 1.4, 0, Math.PI * 2);
                ctx.arc(2.5, 4.5, 1.0, 0, Math.PI * 2);
                ctx.fill();
            }

            ctx.restore();
        }

        // Pinzas de gomita con ojitos (en #30D5C8 y #000F89)
        function drawGummyPliers(s) {
            ctx.save();
            ctx.translate(pliers.x, pliers.y);
            ctx.rotate(pliers.angle);
            ctx.scale(s * 0.96, s * 0.96);

            ctx.shadowColor = 'rgba(0, 15, 137, 0.24)';
            ctx.shadowBlur = 16;
            ctx.shadowOffsetY = 8;

            const pliersGrad = ctx.createLinearGradient(-35, -78, 35, 55);
            pliersGrad.addColorStop(0, '#7DF9EE');
            pliersGrad.addColorStop(0.5, '#30D5C8');
            pliersGrad.addColorStop(1, '#000F89');

            ctx.strokeStyle = pliersGrad;
            ctx.lineCap = 'round';
            ctx.lineJoin = 'round';

            // Mangos superiores
            ctx.lineWidth = 19;
            ctx.beginPath();
            ctx.moveTo(-23, -72);
            ctx.quadraticCurveTo(-12, -26, -4, 0);
            ctx.stroke();

            ctx.beginPath();
            ctx.moveTo(19, -72);
            ctx.quadraticCurveTo(10, -26, 4, 0);
            ctx.stroke();

            // Tenazas inferiores redondeadas
            ctx.lineWidth = 17;
            ctx.beginPath();
            ctx.moveTo(-4, 0);
            ctx.quadraticCurveTo(-29, 22, -12, 44);
            ctx.stroke();

            ctx.beginPath();
            ctx.moveTo(4, 0);
            ctx.quadraticCurveTo(29, 22, 12, 44);
            ctx.stroke();

            // Brillos blancos en las pinzas
            ctx.shadowBlur = 0;
            ctx.strokeStyle = 'rgba(255, 255, 255, 0.75)';
            ctx.lineWidth = 4.2;
            ctx.beginPath();
            ctx.moveTo(-22, -62);
            ctx.lineTo(-12, -22);
            ctx.moveTo(17, -62);
            ctx.lineTo(9, -22);
            ctx.stroke();

            // Perno central blanco
            ctx.fillStyle = '#FFFFFF';
            ctx.beginPath();
            ctx.arc(0, -2, 9, 0, Math.PI * 2);
            ctx.fill();

            // Ojitos expresivos que miran al cursor
            const lookAngle = Math.atan2(pointer.y - pliers.y, pointer.x - pliers.x) - pliers.angle;
            const px = Math.cos(lookAngle) * 2.4;
            const py = Math.sin(lookAngle) * 2.4;

            [[-14, 15], [14, 15]].forEach(([ex, ey]) => {
                ctx.fillStyle = '#FFFFFF';
                ctx.strokeStyle = AZUL.L;
                ctx.lineWidth = 1.6;
                ctx.beginPath();
                ctx.arc(ex, ey, 6.8, 0, Math.PI * 2);
                ctx.fill();
                ctx.stroke();

                ctx.fillStyle = AZUL.L;
                ctx.beginPath();
                ctx.arc(ex + px, ey + py, 3.4, 0, Math.PI * 2);
                ctx.fill();

                ctx.fillStyle = '#FFFFFF';
                ctx.beginPath();
                ctx.arc(ex + px - 1, ey + py - 1, 1.2, 0, Math.PI * 2);
                ctx.fill();
            });

            ctx.restore();
        }

        /* ---------------------------------------------------------------------
           7. LOOP DE ANIMACIÓN PRINCIPAL A 60 FPS
           --------------------------------------------------------------------- */
        function animateStage() {
            ctx.clearRect(0, 0, cw, ch);

            const s = mouthCenter.scale;

            // Física de resorte de la boca
            const k = 0.14, damp = 0.82;
            mouthSpring.vx = (mouthSpring.vx - mouthSpring.x * k) * damp;
            mouthSpring.vy = (mouthSpring.vy - mouthSpring.y * k) * damp;
            mouthSpring.x += mouthSpring.vx;
            mouthSpring.y += mouthSpring.vy;

            mouthSpring.vrot = (mouthSpring.vrot - (mouthSpring.rot - mouthSpring.baseRot) * 0.15) * 0.82;
            mouthSpring.rot += mouthSpring.vrot;

            mouthSpring.vOpen = (mouthSpring.vOpen - (mouthSpring.openFactor - 1) * 0.18) * 0.80;
            mouthSpring.openFactor += mouthSpring.vOpen;

            mouthSpring.squashX = 1 + (mouthSpring.vx * 0.0026) - (mouthSpring.vy * 0.0018);
            mouthSpring.squashY = 1 + (mouthSpring.vy * 0.0026) - (mouthSpring.vx * 0.0018);

            updateTeethAnchors();

            const mx = mouthCenter.x + mouthSpring.x;
            const my = mouthCenter.y + mouthSpring.y;

            // 1. Sombra y reflejo en el piso
            drawFloorShadowAndReflection(mx, my, s);

            // 2. Pinzas detrás si están en su posición de reposo superior derecha (como en tu 2da imagen)
            const pliersBehind = (pliers.autoPullPhase === 0 && !draggedTooth);
            if (pliersBehind) {
                updateAndDrawPliers(s);
            }

            // 3. Interior de la boca (garganta, úvula, pilares y lengua 3D)
            ctx.save();
            ctx.translate(mx, my);
            ctx.rotate(mouthSpring.rot);
            ctx.scale(mouthSpring.squashX, mouthSpring.squashY);
            drawMouthInteriorAndTongue(s, mouthSpring.openFactor);
            ctx.restore();

            // 4. Actualizar física de cada diente y dibujarlos ordenados por capa de profundidad 3D
            teeth.forEach(t => {
                if (t.attached) {
                    if (draggedTooth === t && pointer.down) {
                        const dx = pointer.x - t.homeX;
                        const dy = pointer.y - t.homeY;
                        const dist = Math.hypot(dx, dy);

                        t.x = t.homeX + dx * 0.66;
                        t.y = t.homeY + dy * 0.66;
                        t.angle = t.baseAngle + dx * 0.0055;

                        mouthSpring.vx += dx * 0.004;
                        mouthSpring.vy += dy * 0.004;

                        if (dist > 82 * s) {
                            popToothOut(t, dx * 0.18, dy * 0.18);
                            draggedTooth = null;
                        }
                    } else {
                        t.vx = (t.vx + (t.homeX - t.x) * 0.25) * 0.76;
                        t.vy = (t.vy + (t.homeY - t.y) * 0.25) * 0.76;
                        t.x += t.vx;
                        t.y += t.vy;
                        t.angle += (t.baseAngle - t.angle) * 0.25;
                        t.scale += (1 - t.scale) * 0.16;
                    }
                } else {
                    t.vy += 0.55;
                    t.x += t.vx;
                    t.y += t.vy;
                    t.angle += t.vAngle;
                    t.regrowTimer--;

                    if (t.regrowTimer <= 0) {
                        t.attached = true;
                        t.x = t.homeX;
                        t.y = t.homeY;
                        t.vx = 0;
                        t.vy = t.jaw === 'upper' ? 4 : -4;
                        t.scale = 0.15;
                        spawnGummyBurst(t.homeX, t.homeY, 8);
                    }
                }
            });

            // Ordenar dientes de atrás hacia adelante (layer 0 -> layer 3) para solapamiento 3D realista
            const depthSortedTeeth = [...teeth].sort((a, b) => a.layer - b.layer);
            depthSortedTeeth.forEach(t => {
                if (t.attached) drawSingleTooth(t, s);
            });

            // 5. Encías 3D superiores e inferiores abrazando las raíces de los dientes
            ctx.save();
            ctx.translate(mx, my);
            ctx.rotate(mouthSpring.rot);
            ctx.scale(mouthSpring.squashX, mouthSpring.squashY);
            drawSculptedGumsFront(s, mouthSpring.openFactor);
            ctx.restore();

            // Redibujar los dientes frontales principales (layer >= 2) y los que están volando por encima del borde gingival
            depthSortedTeeth.forEach(t => {
                if (!t.attached || t.layer >= 2 || draggedTooth === t) {
                    drawSingleTooth(t, s);
                }
            });

            // 6. Si las pinzas están jalando activamente un diente, dibujarlas al frente
            if (!pliersBehind) {
                updateAndDrawPliers(s);
            }

            // 7. Partículas de ¡POP! y brillos
            for (let i = sparkles.length - 1; i >= 0; i--) {
                const p = sparkles[i];
                p.x += p.vx;
                p.y += p.vy;
                p.vy += 0.16;
                p.alpha -= 0.026;
                if (p.alpha <= 0) {
                    sparkles.splice(i, 1);
                    continue;
                }
                ctx.save();
                ctx.globalAlpha = p.alpha;
                ctx.fillStyle = p.color;
                ctx.beginPath();
                ctx.arc(p.x, p.y, p.r, 0, Math.PI * 2);
                ctx.fill();
                ctx.restore();
            }

            requestAnimationFrame(animateStage);
        }

        function updateAndDrawPliers(s) {
            let targetX = pliers.homeX + mouthSpring.x * 0.8;
            let targetY = pliers.homeY + mouthSpring.y * 0.8 + Math.sin(performance.now() * 0.003) * 6;
            let targetAngle = 0.22;

            if (pliers.autoPullPhase === 1 && pliers.targetTooth) {
                targetX = pliers.targetTooth.x;
                targetY = pliers.targetTooth.y - 26 * s;
                targetAngle = 0.04;
                if (Math.hypot(pliers.x - targetX, pliers.y - targetY) < 20) {
                    pliers.autoPullPhase = 2;
                }
            } else if (pliers.autoPullPhase === 2 && pliers.targetTooth) {
                pliers.targetTooth.x -= 6.5;
                pliers.targetTooth.y += (pliers.targetTooth.jaw === 'upper' ? 7.5 : -7.5);
                targetX = pliers.targetTooth.x;
                targetY = pliers.targetTooth.y - 20 * s;
                targetAngle = -0.15;
                if (Math.hypot(pliers.targetTooth.x - pliers.targetTooth.homeX, pliers.targetTooth.y - pliers.targetTooth.homeY) > 68 * s) {
                    popToothOut(pliers.targetTooth, -9, pliers.targetTooth.jaw === 'upper' ? 8 : -8);
                    pliers.targetTooth = null;
                    pliers.autoPullPhase = 0;
                }
            } else if (draggedTooth && pointer.down) {
                targetX = draggedTooth.x;
                targetY = draggedTooth.y - 26 * s;
                targetAngle = (draggedTooth.x - draggedTooth.homeX) * 0.005;
            } else if (pointer.active && Math.hypot(pointer.x - mouthCenter.x, pointer.y - mouthCenter.y) < 260 * s) {
                targetX += (pointer.x - mouthCenter.x) * 0.12;
                targetY += (pointer.y - mouthCenter.y) * 0.12;
            }

            pliers.vx = (pliers.vx + (targetX - pliers.x) * 0.18) * 0.75;
            pliers.vy = (pliers.vy + (targetY - pliers.y) * 0.18) * 0.75;
            pliers.x += pliers.vx;
            pliers.y += pliers.vy;
            pliers.angle += (targetAngle - pliers.angle) * 0.18;

            drawGummyPliers(s);
        }

        /* ---------------------------------------------------------------------
           8. TOAST E INICIALIZACIÓN
           --------------------------------------------------------------------- */
        let toastTimer = null;
        function showToast(msg) {
            const box = document.getElementById('toastBox');
            const label = document.getElementById('toastMessage');
            label.textContent = msg;
            box.classList.remove('-translate-y-20', 'opacity-0');
            box.classList.add('translate-y-0', 'opacity-100');
            if (toastTimer) clearTimeout(toastTimer);
            toastTimer = setTimeout(() => {
                box.classList.remove('translate-y-0', 'opacity-100');
                box.classList.add('-translate-y-20', 'opacity-0');
            }, 2200);
        }

        applyLanguage();

        window.onload = function () {
            resizeStage();
            window.addEventListener('resize', resizeStage);
            animateStage();
        };
    </script>
</body>
</html>