const $ = (id) => document.getElementById(id);

const algorithmCode = {
  bubble: {
    language: 'C',
    description: 'Compara elementos vecinos e intercambia los que están en orden incorrecto. En cada pasada, el mayor pendiente queda al final.',
    code: `void bubbleSort(int a[], int n) {
    for (int i = 0; i < n - 1; i++) {
        bool swapped = false;
        for (int j = 0; j < n - i - 1; j++) {
            if (a[j] > a[j + 1]) {
                swap(a[j], a[j + 1]);
                swapped = true;
            }
        }
        if (!swapped) break;
    }
}`
  },
  selection: {
    language: 'C',
    description: 'Busca el valor mínimo de la parte no ordenada y lo coloca en la siguiente posición libre.',
    code: `void selectionSort(int a[], int n) {
    for (int i = 0; i < n - 1; i++) {
        int min = i;
        for (int j = i + 1; j < n; j++) {
            if (a[j] < a[min])
                min = j;
        }
        swap(a[i], a[min]);
    }
}`
  },
  linear: {
    language: 'C',
    description: 'Revisa los elementos uno por uno hasta encontrar el valor buscado o llegar al final.',
    code: `int sequentialSearch(int a[], int n, int target) {
    for (int i = 0; i < n; i++) {
        if (a[i] == target)
            return i;
    }
    return -1;
}`
  },
  binary: {
    language: 'PSEUDOCÓDIGO',
    description: 'Ordena los datos primero. Luego compara el valor buscado con el elemento central y descarta la mitad que no puede contenerlo.',
    code: `ordenar(arreglo)
inicio = 0
fin = longitud(arreglo) - 1

mientras inicio <= fin:
    medio = (inicio + fin) // 2
    si arreglo[medio] == objetivo:
        devolver medio
    si arreglo[medio] < objetivo:
        inicio = medio + 1
    si no:
        fin = medio - 1

devolver -1`
  }
};

const algorithmNames = {
  bubble: 'Burbuja',
  selection: 'Selección',
  linear: 'Búsqueda secuencial',
  binary: 'Búsqueda binaria'
};

const SEARCH_TARGET = 7;
let values = [5, 2, 8, 1, 7, 3, 6, 4];
let activeAlgorithm = 'bubble';
let animationTimer = null;
let animationRunId = 0;
let animationDelay = Number($('speed-control').value);
let isPlaying = false;

function renderBars(array, highlight = {}) {
  const container = $('bars-container');
  const min = Math.min(...array);
  const max = Math.max(...array);
  const spread = max - min;

  if (container.children.length !== array.length) {
    container.replaceChildren();
    array.forEach((_, index) => {
      const column = document.createElement('div');
      column.className = 'bar-column';
      const track = document.createElement('div');
      track.className = 'bar-track';
      const bar = document.createElement('div');
      bar.className = 'bar';
      track.appendChild(bar);

      const indexLabel = document.createElement('span');
      indexLabel.className = 'bar-index';
      indexLabel.textContent = index;
      column.append(track, indexLabel);
      container.appendChild(column);
    });
  }

  [...container.children].forEach((column, index) => {
    const value = array[index];
    const bar = column.querySelector('.bar');
    const height = spread === 0 ? 68 : 25 + ((value - min) / spread) * 70;
    bar.style.height = `${height}%`;
    bar.textContent = value;
    bar.setAttribute('aria-label', `Índice ${index}, valor ${value}`);
  });

  container.setAttribute('aria-label', `Arreglo: ${array.join(', ')}`);
  applyHighlights(highlight);
}

function applyHighlights(highlight = {}) {
  const barElements = [...$('bars-container').querySelectorAll('.bar')];
  barElements.forEach(bar => bar.classList.remove('comparing', 'swapping', 'fixed', 'checking', 'found'));

  (highlight.compare || []).forEach(index => barElements[index]?.classList.add('comparing'));
  (highlight.swap || []).forEach(index => barElements[index]?.classList.add('swapping'));
  (highlight.fixed || []).forEach(index => barElements[index]?.classList.add('fixed'));
  if (highlight.checking != null) barElements[highlight.checking]?.classList.add('checking');
  if (highlight.found != null) barElements[highlight.found]?.classList.add('found');
}

function makeStep(array, message, highlight = {}) {
  return { array: array.slice(), message, highlight };
}

function buildBubbleTrace(input) {
  const array = input.slice();
  const trace = [makeStep(array, 'Estado inicial del arreglo.')];

  for (let i = 0; i < array.length - 1; i++) {
    let swapped = false;
    for (let j = 0; j < array.length - i - 1; j++) {
      trace.push(makeStep(array, `Comparando ${array[j]} y ${array[j + 1]}.`, {
        compare: [j, j + 1],
        fixed: Array.from({ length: i }, (_, index) => array.length - 1 - index)
      }));

      if (array[j] > array[j + 1]) {
        [array[j], array[j + 1]] = [array[j + 1], array[j]];
        swapped = true;
        trace.push(makeStep(array, `Intercambio: ${array[j + 1]} ↔ ${array[j]}.`, {
          swap: [j, j + 1],
          fixed: Array.from({ length: i }, (_, index) => array.length - 1 - index)
        }));
      }
    }

    trace.push(makeStep(array, `Pasada ${i + 1} terminada.`, {
      fixed: Array.from({ length: i + 1 }, (_, index) => array.length - 1 - index)
    }));
    if (!swapped) break;
  }

  trace.push(makeStep(array, '¡Arreglo ordenado!', {
    fixed: array.map((_, index) => index)
  }));
  return trace;
}

function buildSelectionTrace(input) {
  const array = input.slice();
  const trace = [makeStep(array, 'Estado inicial del arreglo.')];

  for (let i = 0; i < array.length - 1; i++) {
    let minIndex = i;
    for (let j = i + 1; j < array.length; j++) {
      trace.push(makeStep(array, `Buscando el mínimo: comparando ${array[minIndex]} con ${array[j]}.`, {
        compare: [minIndex, j],
        fixed: Array.from({ length: i }, (_, index) => index)
      }));
      if (array[j] < array[minIndex]) minIndex = j;
    }

    if (minIndex !== i) {
      [array[i], array[minIndex]] = [array[minIndex], array[i]];
      trace.push(makeStep(array, `Intercambio: ${array[i]} queda en la posición ${i}.`, {
        swap: [i, minIndex],
        fixed: Array.from({ length: i + 1 }, (_, index) => index)
      }));
    } else {
      trace.push(makeStep(array, `${array[i]} ya está en la posición correcta.`, {
        fixed: Array.from({ length: i + 1 }, (_, index) => index)
      }));
    }
  }

  trace.push(makeStep(array, '¡Arreglo ordenado!', {
    fixed: array.map((_, index) => index)
  }));
  return trace;
}

function buildSequentialTrace(array, target) {
  const trace = [makeStep(array, `Buscando ${target} de izquierda a derecha.`)];
  for (let index = 0; index < array.length; index++) {
    if (array[index] === target) {
      trace.push(makeStep(array, `¡Encontrado! ${target} está en el índice ${index}.`, { found: index }));
      return trace;
    }
    trace.push(makeStep(array, `Revisando el índice ${index}: ${array[index]}.`, { checking: index }));
  }
  trace.push(makeStep(array, `${target} no aparece en el arreglo.`));
  return trace;
}

function buildBinaryTrace(sortedArray, target) {
  const trace = [makeStep(sortedArray, `Arreglo ordenado para buscar ${target}.`)];
  let low = 0;
  let high = sortedArray.length - 1;

  while (low <= high) {
    const middle = Math.floor((low + high) / 2);
    const value = sortedArray[middle];
    if (value === target) {
      trace.push(makeStep(sortedArray, `¡Encontrado! ${target} está en el índice ${middle}.`, { found: middle }));
      return trace;
    }

    trace.push(makeStep(sortedArray, `Revisando el centro: ${value} en el índice ${middle}.`, {
      checking: middle
    }));

    if (value < target) {
      low = middle + 1;
      trace.push(makeStep(sortedArray, `${value} < ${target}: se descarta la mitad izquierda.`));
    } else {
      high = middle - 1;
      trace.push(makeStep(sortedArray, `${value} > ${target}: se descarta la mitad derecha.`));
    }
  }

  trace.push(makeStep(sortedArray, `${target} no aparece en el arreglo ordenado.`));
  return trace;
}

function updateAlgorithmPanel() {
  const details = algorithmCode[activeAlgorithm];
  $('algorithm-code').textContent = details.code;
  $('algorithm-description').textContent = details.description;
  $('code-language').textContent = details.language;
  document.querySelectorAll('.algorithm-tab').forEach(button => {
    const active = button.dataset.algorithm === activeAlgorithm;
    button.classList.toggle('is-active', active);
    button.setAttribute('aria-pressed', String(active));
  });
  $('visual-title').textContent = algorithmNames[activeAlgorithm];
}

function setStatus(message, isError = false) {
  const status = $('status-message');
  status.textContent = message;
  status.classList.toggle('is-error', isError);
}

function cancelAnimation() {
  animationRunId++;
  clearTimeout(animationTimer);
  animationTimer = null;
  isPlaying = false;
  $('run-button').disabled = false;
  $('run-button').innerHTML = '<span aria-hidden="true">▶</span> Ejecutar Animación';
}

function playTrace(trace, isSorting) {
  cancelAnimation();
  const runId = animationRunId;
  let stepIndex = 0;
  isPlaying = true;
  $('run-button').disabled = true;
  $('run-button').textContent = 'Animando…';

  const playNextStep = () => {
    if (runId !== animationRunId) return;
    const step = trace[stepIndex];
    renderBars(step.array, step.highlight);
    setStatus(step.message);
    $('step-count').textContent = `${stepIndex + 1} / ${trace.length}`;
    stepIndex++;

    if (stepIndex < trace.length) {
      animationTimer = setTimeout(playNextStep, animationDelay);
      return;
    }

    isPlaying = false;
    animationTimer = null;
    $('run-button').disabled = false;
    $('run-button').innerHTML = '<span aria-hidden="true">▶</span> Ejecutar Animación';
    if (isSorting) values = trace[trace.length - 1].array.slice();
  };

  playNextStep();
}

function executeAnimation() {
  const inputValues = readArrayInput();
  if (!inputValues) return;
  values = inputValues;

  let trace;
  let isSorting = false;

  if (activeAlgorithm === 'bubble') {
    trace = buildBubbleTrace(values);
    isSorting = true;
  } else if (activeAlgorithm === 'selection') {
    trace = buildSelectionTrace(values);
    isSorting = true;
  } else {
    if (activeAlgorithm === 'linear') {
      trace = buildSequentialTrace(values, SEARCH_TARGET);
    } else {
      values = values.slice().sort((a, b) => a - b);
      trace = buildBinaryTrace(values, SEARCH_TARGET);
    }
  }

  renderBars(trace[0].array);
  $('step-count').textContent = `0 / ${trace.length}`;
  setStatus(`Preparando ${algorithmNames[activeAlgorithm]}…`);
  playTrace(trace, isSorting);
}

function readArrayInput() {
  const rawInput = $('array-input').value.trim();
  const parts = rawInput.split(',').map(part => part.trim());
  if (!rawInput || parts.some(part => !/^[+-]?\d+$/.test(part))) {
    setStatus('Ingresa números enteros separados por comas.', true);
    return null;
  }
  const parsed = parts.map(Number);
  if (!parsed.every(Number.isInteger)) {
    setStatus('Ingresa números enteros válidos.', true);
    return;
  }

  return parsed;
}

document.querySelectorAll('.algorithm-tab').forEach(button => {
  button.addEventListener('click', () => {
    cancelAnimation();
    activeAlgorithm = button.dataset.algorithm;
    updateAlgorithmPanel();
    renderBars(values);
    $('step-count').textContent = 'Listo';
    setStatus(`${algorithmNames[activeAlgorithm]} seleccionado.`);
  });
});

$('edit-button').addEventListener('click', () => {
  $('array-input').focus();
  $('array-input').select();
});

$('run-button').addEventListener('click', executeAnimation);
$('speed-control').addEventListener('input', event => {
  animationDelay = Number(event.target.value);
  $('speed-value').textContent = `${animationDelay} ms`;
});

updateAlgorithmPanel();
renderBars(values);

function applyTheme(theme) {
  const isLight = theme === 'light';
  document.body.classList.toggle('light-mode', isLight);
  document.documentElement.style.colorScheme = isLight ? 'light' : 'dark';
  document.querySelector('meta[name="theme-color"]')?.setAttribute(
    'content',
    isLight ? '#f4f7fb' : '#0b0d17'
  );
}

function syncThemeWithParent() {
  try {
    if (window.parent && window.parent !== window) {
      const isLight = window.parent.document.body.classList.contains('light-mode');
      applyTheme(isLight ? 'light' : 'dark');
      return;
    }
  } catch (error) {
    console.debug('No se pudo sincronizar el tema con el portafolio.', error);
  }

  let savedTheme = null;
  try {
    savedTheme = localStorage.getItem('theme');
  } catch (error) {
    console.debug('No se pudo leer la preferencia de tema del simulador.', error);
  }
  applyTheme(savedTheme === 'light' ? 'light' : 'dark');
}

window.addEventListener('message', (event) => {
  if (event.data?.type !== 'theme-change') return;
  applyTheme(event.data.theme);
});

syncThemeWithParent();
