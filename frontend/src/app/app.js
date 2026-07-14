import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Navbar } from './core/navbar/navbar';
import * as i0 from "@angular/core";
export class App {
    title = signal('frontend', /* @ts-ignore */
    ...(ngDevMode ? [{ debugName: "title" }] : /* istanbul ignore next */ []));
    static ɵfac = function App_Factory(__ngFactoryType__) { return new (__ngFactoryType__ || App)(); };
    static ɵcmp = /*@__PURE__*/ i0.ɵɵdefineComponent({ type: App, selectors: [["app-root"]], decls: 5, vars: 0, consts: [[1, "page"]], template: function App_Template(rf, ctx) { if (rf & 1) {
            i0.ɵɵelementStart(0, "h1", 0);
            i0.ɵɵtext(1, "My own website!");
            i0.ɵɵelementEnd();
            i0.ɵɵelementStart(2, "aside");
            i0.ɵɵelement(3, "navbar");
            i0.ɵɵelementEnd();
            i0.ɵɵelement(4, "router-outlet", 0);
        } }, dependencies: [RouterOutlet, Navbar], encapsulation: 2 });
}
(() => { (typeof ngDevMode === "undefined" || ngDevMode) && i0.ɵsetClassMetadata(App, [{
        type: Component,
        args: [{ selector: 'app-root', imports: [RouterOutlet, Navbar], template: "\n<h1 class=\"page\">My own website!</h1>\n\n<aside>\n    <navbar></navbar>\n</aside>\n\n<router-outlet class=\"page\"></router-outlet>\n" }]
    }], null, null); })();
(() => { (typeof ngDevMode === "undefined" || ngDevMode) && i0.ɵsetClassDebugInfo(App, { className: "App", filePath: "src/app/app.ts", lineNumber: 12 }); })();
