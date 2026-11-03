// Convierte la landing original en un recurso local. No ejecuta código del HTML.
const fs=require('node:fs'),path=require('node:path');
const source=process.argv[2];if(!source)throw new Error('Indica la ruta de la landing HTML original.');
const dest=path.resolve(__dirname,'../src/main/webapp');
let html=fs.readFileSync(source,'utf8');
const classes=new Set();for(const match of html.matchAll(/class="([^"]*)"/g))for(const item of match[1].split(/\s+/))classes.add(item);
// Subconjunto explícito de utilidades que usa esta landing, sin dependencia de CDN.
const base={absolute:'position:absolute',relative:'position:relative',fixed:'position:fixed',hidden:'display:none',block:'display:block',inline:'display:inline',flex:'display:flex',grid:'display:grid','flex-col':'flex-direction:column','flex-wrap':'flex-wrap:wrap','items-start':'align-items:flex-start','items-end':'align-items:flex-end','items-center':'align-items:center','justify-between':'justify-content:space-between','justify-center':'justify-content:center','grid-cols-2':'grid-template-columns:repeat(2,minmax(0,1fr))','inset-0':'inset:0','inset-x-0':'left:0;right:0','w-full':'width:100%','h-full':'height:100%','w-screen':'width:100vw','h-screen':'height:100vh','mx-auto':'margin-left:auto;margin-right:auto','my-auto':'margin-top:auto;margin-bottom:auto','max-w-md':'max-width:28rem','rounded-full':'border-radius:9999px','rounded-lg':'border-radius:.5rem','rounded-xl':'border-radius:.75rem','rounded-3xl':'border-radius:1.5rem','overflow-hidden':'overflow:hidden','pointer-events-none':'pointer-events:none','pointer-events-auto':'pointer-events:auto','select-none':'user-select:none','cursor-grab':'cursor:grab','cursor-grabbing':'cursor:grabbing','text-center':'text-align:center','text-xs':'font-size:.75rem;line-height:1rem','text-sm':'font-size:.875rem;line-height:1.25rem','text-base':'font-size:1rem;line-height:1.5rem','text-2xl':'font-size:1.5rem;line-height:2rem','text-3xl':'font-size:1.875rem;line-height:2.25rem','text-4xl':'font-size:2.25rem;line-height:2.5rem','font-medium':'font-weight:500','font-semibold':'font-weight:600','font-bold':'font-weight:700','font-extrabold':'font-weight:800','font-display':'font-family:"Arial Rounded MT Bold","Trebuchet MS",sans-serif','tracking-tight':'letter-spacing:-.025em','tracking-wide':'letter-spacing:.025em','tracking-wider':'letter-spacing:.05em','leading-relaxed':'line-height:1.625',uppercase:'text-transform:uppercase',border:'border-width:1px',transform:'transform:translate(var(--tx,0),var(--ty,0)) scale(var(--scale,1))',transition:'transition:all .15s ease','transition-all':'transition:all .15s ease','shadow-sm':'box-shadow:0 1px 3px #0b1f3f15','shadow-md':'box-shadow:0 4px 6px #0b1f3f1a','shadow-xl':'box-shadow:0 20px 25px #0b1f3f22','shadow-2xl':'box-shadow:0 25px 50px #0b1f3f40','drop-shadow-sm':'filter:drop-shadow(0 1px 1px #0001)','backdrop-blur-md':'backdrop-filter:blur(12px)','animate-ping':'animation:ping 1s cubic-bezier(0,0,.2,1) infinite'};
function size(v){return v.startsWith('[')?v.slice(1,-1):v==='1/2'?'50%':Number(v)*.25+'rem';}
function color(v){let m=v.match(/^(\[[^\]]+\]|white)(?:\/(\d+))?$/);if(!m)return null;let c=m[1]==='white'?'#ffffff':m[1].slice(1,-1);if(m[2]){let hex=c.slice(1);c=`rgba(${parseInt(hex.slice(0,2),16)},${parseInt(hex.slice(2,4),16)},${parseInt(hex.slice(4,6),16)},${Number(m[2])/100})`;}return c;}
function rule(c){if(base[c])return base[c];let m;
 if(m=c.match(/^(-?)translate-([xy])-(.+)$/))return `--t${m[2]}:${m[1]}${size(m[3])};transform:translate(var(--tx,0),var(--ty,0)) scale(var(--scale,1))`;
 if(m=c.match(/^scale-(\d+)$/))return `--scale:${Number(m[1])/100};transform:translate(var(--tx,0),var(--ty,0)) scale(var(--scale,1))`;
 if(m=c.match(/^(-?)(top|bottom|left|right)-(.+)$/))return `${m[2]}:${m[1]}${size(m[3])}`;
 if(m=c.match(/^(w|h|max-w)-(.+)$/))return `${{'w':'width','h':'height','max-w':'max-width'}[m[1]]}:${size(m[2])}`;
 if(m=c.match(/^(p|px|py|pt|pb|pl|pr|m|mb|ml|mr|gap)-(.+)$/)){let props={p:['padding'],px:['padding-left','padding-right'],py:['padding-top','padding-bottom'],pt:['padding-top'],pb:['padding-bottom'],pl:['padding-left'],pr:['padding-right'],m:['margin'],mb:['margin-bottom'],ml:['margin-left'],mr:['margin-right'],gap:['gap']};return props[m[1]].map(p=>p+':'+size(m[2])).join(';');}
 if(m=c.match(/^z-(\d+)$/))return `z-index:${m[1]}`;
 if(m=c.match(/^opacity-(\d+)$/))return `opacity:${Number(m[1])/100}`;
 if(m=c.match(/^duration-(\d+)$/))return `transition-duration:${m[1]}ms`;
 if(m=c.match(/^rounded-\[(.+)\]$/))return `border-radius:${m[1]}`;
 if(m=c.match(/^leading-\[(.+)\]$/))return `line-height:${m[1]}`;
 if(m=c.match(/^text-\[(\d[^\]]*)\]$/))return `font-size:${m[1]}`;
 if(m=c.match(/^border-(\d+|\[.+\])$/))return `border-width:${m[1].startsWith('[')?m[1].slice(1,-1):m[1]+'px'}`;
 if(m=c.match(/^(bg|text|border)-(.+)$/)){let value=color(m[2]);if(value)return `${{bg:'background-color',text:'color',border:'border-color'}[m[1]]}:${value}`;}
 if(c==='space-y-4'||c==='space-y-5')return null;
 return undefined;
}
const own=new Set(['smylive-stage','floor-horizon','giant-brand-type','top-notch','bottom-notch','gummy-cta-btn','status-pill','fun-outline-btn']);let css='/* Utilidades locales de la landing SMYLIVE. Generado por tools/adaptar-landing.cjs */\n*,::before,::after{box-sizing:border-box;border-width:0;border-style:solid;border-color:#e5e7eb}body{margin:0}h1,p{margin:0}button,a{color:inherit}button{font:inherit;cursor:pointer;background:transparent}a{text-decoration:none}svg,canvas{display:block;vertical-align:middle}@keyframes ping{75%,100%{transform:scale(2);opacity:0}}\n';let unknown=[];
const ordered=[...classes].sort((a,b)=>{let rank=c=>c.startsWith('xl:')?4:c.startsWith('lg:')?3:c.startsWith('md:')?2:c.startsWith('sm:')?1:0;return rank(a)-rank(b);});
for(const full of ordered){let c=full,media='',pseudo='';if(/^(sm|md|lg|xl):/.test(c)){let br=c.split(':')[0];media=`@media(min-width:${{sm:640,md:768,lg:1024,xl:1280}[br]}px)`;c=c.slice(br.length+1);}if(/^(hover|active):/.test(c)){let state=c.split(':')[0];pseudo=':'+state;c=c.slice(state.length+1);}let selector='.'+full.replace(/[^a-zA-Z0-9_-]/g,x=>'\\'+x)+pseudo;
 if(c.startsWith('space-y-')){css+=`${media?media+'{':''}${selector}>*+*{margin-top:${size(c.slice(8))}}${media?'}':''}\n`;continue;}
 let value=rule(c);if(value===undefined){if(!own.has(c))unknown.push(c);continue;}if(value)css+=`${media?media+'{':''}${selector}{${value}}${media?'}':''}\n`;
}
if(unknown.length)throw new Error('Utilidades sin resolver: '+unknown.join(', '));
fs.writeFileSync(path.join(dest,'assets/landing.css'),css);
html=html.replace(/<script src="https:\/\/cdn\.tailwindcss\.com"><\/script>/,'<link rel="stylesheet" href="assets/landing.css">');
html=html.replace(/<link[^>]+(?:fonts\.googleapis|fonts\.gstatic)[^>]*>/g,'');
html=html.replace(/<script>\s*tailwind\.config\s*=[\s\S]*?<\/script>/,'');
html=html.replaceAll("'Plus Jakarta Sans', sans-serif","'Segoe UI', sans-serif").replaceAll("'Fredoka', sans-serif","'Arial Rounded MT Bold', 'Trebuchet MS', sans-serif");
html=html.replace('<title>Smylive Clinic — Paleta A·Z·U·L</title>','<title>SMYLIVE · Experiencia interactiva</title>');
html=html.replace('animateStage();\n        };','animateStage();\n            toggleLanguage();\n        };');
fs.writeFileSync(path.join(dest,'experiencia.html'),html);
console.log('Landing adaptada: '+classes.size+' utilidades; sin recursos externos.');
