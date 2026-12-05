// Dummy controls: ?state=before|after, ?variant=a|b, ?theme=light|dark|system — kept in the URL so
// every combination can be linked and screenshotted.
(function () {
  const root = document.documentElement;
  const params = new URLSearchParams(location.search);
  const state = { state: params.get('state') || 'after', variant: params.get('variant') || 'a', theme: params.get('theme') || 'system' };

  function apply() {
    root.classList.toggle('is-before', state.state === 'before');
    root.dataset.crestVariant = state.variant;
    if (state.theme === 'system') root.removeAttribute('data-theme'); else root.dataset.theme = state.theme;
    const p = new URLSearchParams(state);
    history.replaceState(null, '', location.pathname + '?' + p);
    document.querySelectorAll('.dummy-bar button').forEach(b => b.setAttribute('aria-pressed', String(state[b.dataset.key] === b.dataset.value)));
    document.querySelectorAll('.dummy-bar a[data-keep]').forEach(a => { a.href = a.getAttribute('data-keep') + '?' + p; });
  }

  const screens = [['index.html', 'Übersicht'], ['spieltag.html', 'Spieltag + Tabelle'], ['startseite.html', 'Startseite'],
                   ['verein.html', 'Vereinsseite'], ['spiel.html', 'Spielbühne'], ['fixes.html', 'Schrift-Fixes']];
  const bar = document.createElement('div');
  bar.className = 'dummy-bar';
  bar.innerHTML = `<strong>Click-Dummy Iteration 1</strong>
    <nav>${screens.map(([h, t]) => `<a data-keep="${h}" href="${h}">${t}</a>`).join(' · ')}</nav>
    <fieldset><legend>Stand</legend><button data-key="state" data-value="before">Vorher (heute)</button><button data-key="state" data-value="after">Nachher</button></fieldset>
    <fieldset><legend>Wappen-Ersatz</legend><button data-key="variant" data-value="a">A Scheibe</button><button data-key="variant" data-value="b">B Ring</button></fieldset>
    <fieldset><legend>Modus</legend><button data-key="theme" data-value="system">System</button><button data-key="theme" data-value="light">Hell</button><button data-key="theme" data-value="dark">Dunkel</button></fieldset>`;
  bar.addEventListener('click', e => {
    const b = e.target.closest('button[data-key]');
    if (!b) return;
    state[b.dataset.key] = b.dataset.value;
    apply();
  });
  document.body.prepend(bar);
  apply();
})();
