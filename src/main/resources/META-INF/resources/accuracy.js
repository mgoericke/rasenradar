// Use the same theme colours as the probability and comparison bars.
(function () {
  if (!window.Chart) return;
  document.querySelectorAll('canvas[id^="accuracy-"]').forEach(function (el) {
    var dataEl = document.getElementById('accuracy-data-' + el.id.substring('accuracy-'.length));
    if (!dataEl) return;
    var data = JSON.parse(dataEl.textContent);
    var container = el.closest('.accuracy-development');
    var token = function (name) { return getComputedStyle(el).getPropertyValue(name).trim(); };
    var chart;
    function draw() {
      if (chart) chart.destroy();
      var datasets = [{ label: 'KI-Vorschau', data: data.rates, backgroundColor: token('--accuracy-ki'), borderRadius: 3 }];
      if (el.dataset.showBaseline === 'true') {
        datasets.push({ label: 'Basisprognose', data: data.baselineRates, backgroundColor: token('--accuracy-base'), borderRadius: 3 });
      }
      chart = new Chart(el, {
        type: 'bar',
        data: { labels: data.labels, datasets: datasets },
        options: {
          animation: false, maintainAspectRatio: false, color: token('--ink-soft'),
          font: { family: token('--text') },
          interaction: { mode: 'index', intersect: false },
          scales: {
            y: { min: 0, max: 100, grid: { color: token('--line') }, ticks: { color: token('--ink-soft'), stepSize: 25, callback: function (v) { return v + ' %'; } } },
            x: { grid: { display: false }, ticks: { color: token('--ink-soft'), maxTicksLimit: 6, maxRotation: 0 } }
          },
          plugins: {
            legend: { position: 'bottom', labels: { color: token('--ink-soft'), usePointStyle: true, pointStyle: 'rectRounded' } },
            tooltip: { callbacks: { label: function (c) { return c.dataset.label + ': ' + c.parsed.y + ' % · ' + data.counts[c.dataIndex] + ' Vorschauen'; } } }
          }
        }
      });
    }
    container.hidden = false;
    draw();
    var observer = new MutationObserver(draw);
    observer.observe(document.documentElement, { attributes: true, attributeFilter: ['data-theme'] });
    var theme = window.matchMedia('(prefers-color-scheme: dark)');
    theme.addEventListener('change', draw);
    container.addEventListener('htmx:beforeCleanupElement', function (event) {
      if (event.target !== container) return;
      observer.disconnect();
      theme.removeEventListener('change', draw);
      chart.destroy();
    });
  });
})();
