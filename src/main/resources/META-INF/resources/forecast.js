// Alternate representations of the same (server-rendered) probabilities.
(function () {
  document.querySelectorAll('.forecast-probabilities').forEach(function (section) {
    var controls = section.querySelector('.probability-switch');
    controls.hidden = false;
    controls.addEventListener('click', function (event) {
      var button = event.target.closest('[data-chart-view]');
      if (!button) return;
      section.dataset.probabilityView = button.dataset.chartView;
      controls.querySelectorAll('button').forEach(function (item) {
        item.setAttribute('aria-pressed', String(item === button));
      });
    });
  });

  var history = document.querySelector('.forecast-history-chart');
  if (!history || !window.Chart) return;
  var snapshots = Array.from(document.querySelectorAll('.forecast-dashboard')).reverse();
  if (snapshots.length < 2) return;
  var token = function (name) { return getComputedStyle(history).getPropertyValue(name).trim(); };
  function outcomeColor(key) {
    var row = snapshots[0].querySelector('.probability-row.' + key + ' .probability-track > span');
    return getComputedStyle(row).backgroundColor;
  }
  var series = [
    { key: 'home', title: 'Heimsieg', dash: [] },
    { key: 'draw', title: 'Remis', dash: [4, 4] },
    { key: 'away', title: 'Auswärtssieg', dash: [8, 3] }
  ];
  var chart;
  function draw() {
    if (chart) chart.destroy();
    chart = new Chart(history.querySelector('canvas'), {
      type: 'line',
      data: {
        labels: snapshots.map(function (s) { return s.dataset.created + (s.dataset.backtest === 'true' ? ' (Rücktest)' : ''); }),
        datasets: series.map(function (s) {
          return { label: s.title, data: snapshots.map(function (p) { return Number(p.dataset[s.key]); }),
            borderColor: outcomeColor(s.key), backgroundColor: outcomeColor(s.key), borderDash: s.dash, pointRadius: 4, tension: 0 };
        })
      },
      options: {
        animation: false, maintainAspectRatio: false, color: token('--ink-soft'),
        interaction: { intersect: false, mode: 'index' },
        scales: {
          x: { grid: { display: false }, ticks: { color: token('--ink-soft'), maxTicksLimit: 5, maxRotation: 0, callback: function (v) { return this.getLabelForValue(v).split(', '); } } },
          y: { min: 0, max: 100, grid: { color: token('--line') }, ticks: { color: token('--ink-soft'), stepSize: 25, callback: function (v) { return v + ' %'; } } }
        },
        plugins: { legend: { position: 'bottom', labels: { color: token('--ink-soft'), usePointStyle: true } },
          tooltip: { callbacks: { label: function (c) { return c.dataset.label + ': ' + c.parsed.y + ' %'; } } } }
      }
    });
  }
  history.hidden = false;
  draw();
  var observer = new MutationObserver(draw);
  observer.observe(document.documentElement, { attributes: true, attributeFilter: ['data-theme'] });
  var theme = window.matchMedia('(prefers-color-scheme: dark)');
  theme.addEventListener('change', draw);
  history.addEventListener('htmx:beforeCleanupElement', function (event) {
    if (event.target !== history) return;
    observer.disconnect();
    theme.removeEventListener('change', draw);
    chart.destroy();
  });
})();
