// Main JavaScript for Structured Concurrency Presentation

document.addEventListener('DOMContentLoaded', () => {
    // Initialize Reveal.js
    const deck = new Reveal({
        // Presentation settings
        width: 1200,
        height: 750, // Increased height
        margin: 0.01, // Minimum margin
        minScale: 0.1, // Lower minimum scale
        maxScale: 2.0,
        
        // Display settings
        controls: true,
        progress: true,
        center: true,
        hash: true,
        
        // Transition settings
        transition: 'slide', // none/fade/slide/convex/concave/zoom
        transitionSpeed: 'default', // default/fast/slow
        
        // Enable features
        highlight: {
            tabReplace: '    ',
            escapeHTML: false
        },
        
        // Plugins
        plugins: [ RevealMarkdown, RevealHighlight, RevealNotes ]
    });
    
    // Initialize the presentation
    deck.initialize();
    
    // Enable code highlighting
    document.querySelectorAll('pre code').forEach((block) => {
        hljs.highlightBlock(block);
    });
});

// Add a help tooltip showing keyboard shortcuts when '?' is pressed
Reveal.registerKeyboardShortcut('?', 'Show help');
