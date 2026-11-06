1. A melhor escolha: Bibliotecas de Ícones Vetoriais (SVG)
Em vez de usar emojis puros (que variam muito de visual dependendo do sistema operacional do cliente — Windows, Android, macOS), o ideal é usar uma biblioteca de ícones SVG estilizados (como ícones de linha ou preenchidos). As melhores opções modulares e amplas são:

Lucide Icons (lucide-react / lucide): É atualmente a biblioteca favorita da comunidade. Ela é extremamente modular (permite importar apenas os ícones que você usa), tem uma estética moderna, limpa e possui milhares de ícones cobrindo absolutamente tudo (comida, limpeza, utilidades, eletrônicos, etc.).

Phosphor Icons (phosphor-react): Outra excelente alternativa, muito usada em aplicações modernas, com variações de estilo (duotone, fill, regular) que combinam muito com interfaces calorosas como a sua.

FontAwesome ou Heroicons: Clássicos, mas o Lucide costuma se encaixar melhor em aplicações estilo SaaS/PDV pelo minimalismo.


export const EMOJI_CATEGORIES = {
  geral: ['📦', '🏷️', '⭐'],
  padaria: ['🥖', '🥐', '🍞', '🥪'],
  doces: ['🍰', '🍩', '🍫', '🍪', '🧁'],
  salgados: ['🧀', '🍗', '🥟', 'coxinha'...],
  bebidas: ['☕', '🥛', '🍊', '🍺', '🧃'],
  limpeza: ['🧹', '🧽', '🧼', '</i>']
};


