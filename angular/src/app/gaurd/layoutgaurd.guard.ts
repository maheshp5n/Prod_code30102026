import { state } from '@angular/animations';
import { Injectable } from '@angular/core';
import { Router, ActivatedRoute, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';

@Injectable()
export class LayoutgaurdGuard  {
  nav = [];
  constructor(private _router: Router) { }
  canActivate(route: ActivatedRouteSnapshot, state: RouterStateSnapshot) {
    const loginData = localStorage.getItem('login');
    if (loginData) {
      return true;
    }
    this._router.navigate(['/login'], { queryParams: { returnurl: state.url } });
    return false;
  }
  canActivateChild(route: ActivatedRouteSnapshot, state: RouterStateSnapshot) {
    const loginData = localStorage.getItem('login');
    if (!loginData) {
      this._router.navigate(['/login']);
      return false;
    }
    
    const url = state.url;
    try {
      const userNav = JSON.parse(loginData);
      //console.log(`URL Routing ==>${url}`);

      if (!userNav || !userNav.nav || !Array.isArray(userNav.nav)) {
        return true;
      }

      const normalizedRequestedUrl = this.normalizeUrl(url);
      for (let i = 0; i < userNav.nav.length; i++) {
        const navUrl = this.normalizeUrl(userNav.nav[i]?.url || userNav.nav[i]?.defaultUrl);
        if (navUrl && normalizedRequestedUrl.indexOf(navUrl) >= 0) {
          return true;
        }
      }
    } catch (e) {
      console.error('Error parsing login data:', e);
      return false;
    }

    if(url.toString()==='/403' ||url.toString()==='/objectactionhistory'){
      return true;
    }
    if(url.toString().indexOf('/details')>=0){
      return true;
    }
    if(url.toString().indexOf('/objectactionhistory?object')>=0){
      return true;
    }
    this._router.navigate(['/403']);
    return false;
  }

  private normalizeUrl(rawUrl: any): string {
    if (rawUrl === null || rawUrl === undefined) {
      return '';
    }

    let url = String(rawUrl).trim();
    if (!url || url === '#') {
      return '';
    }

    url = url.replace(/^https?:\/\/[^/]+/i, '');
    url = url.replace(/^\/?#\/?/, '/');

    if (!url.startsWith('/')) {
      url = `/${url}`;
    }

    return url.replace(/\/{2,}/g, '/');
  }
}
