function entrarComo(tipo)
{
    if(tipo == 'admin')
    {
        window.location.href = 'admin.html';
    }
    else
    {
        window.location.href = 'usuario.html';
    }
}