const URL="https://kpllbvxcwywfnbixvtnb.supabase.co/rest/v1/usuarios";
const API_KEY='eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImtwbGxidnhjd3l3Zm5iaXh2dG5iIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjIyNzg0NzcsImV4cCI6MjA3Nzg1NDQ3N30.WFriqkv_vxx6uyI2EpKtOsCpAZL6nVPVZ-HUfBpf2Dw';
//1. OBTENER TODOS LOS USUARIOS DE LA TABLA DE USUARIOS
console.log('procesando punto 1. obteniendo todos los                                                                                                                                                                                         datos de la tabla usuarios>>>...');
fetch(URL,{headers:{'apikey':API_KEY}})
.then(r=>r.json())
.then(data=>console.log('todos los datos de usuarios esta aasi :',data));

